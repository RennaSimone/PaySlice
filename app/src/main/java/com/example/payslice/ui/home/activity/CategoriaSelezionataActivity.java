package com.example.payslice.ui.home.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.adapter.TransazioneAdapter;
import com.example.payslice.model.User;
import com.example.payslice.repository.CategoriaRepository;
import com.example.payslice.repository.TransazioneRepository;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;
import com.example.payslice.ui.welcome.viewmodel.UserViewModel;

import java.util.Locale;

public class CategoriaSelezionataActivity extends AppCompatActivity {

    private TransazioneViewModel transazioneViewModel;
    private CategoriaViewModel categoriaViewModel;

    private TextView textViewNomeCategoria, textViewImporto;
    private Button indietroButton;

    private int categoriaId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categoria_selezionata);

        CategoriaRepository categoriaRepository = new CategoriaRepository(this);
        categoriaViewModel = new CategoriaViewModel(categoriaRepository);

        // Recupera l'ID della categoria dall'Intent
        Intent receivedIntent = getIntent();
        categoriaId = receivedIntent.getIntExtra("CATEGORIA_ID", -1);

        textViewImporto = findViewById(R.id.importo_Categoria);
        textViewNomeCategoria = findViewById(R.id.textView_NomeCategoria);

        categoriaViewModel.getCategoriaById(categoriaId).observe(this, categoria -> {
            if (categoria != null) {
                textViewNomeCategoria.setText(categoria.getNome());
                textViewImporto.setText(String.format(Locale.getDefault(), "€ %.2f", categoria.getImporto()));
            }
        });
        UserViewModel userViewModel = new ViewModelProvider(this).get(UserViewModel.class);
        User user = userViewModel.getLoggedUser();

        // Inizializza il ViewModel e Repository
        TransazioneRepository transazioneRepository = new TransazioneRepository(this, user.getIdToken());
        TransazioneViewModelFactory transazioneViewModelFactory = new TransazioneViewModelFactory(transazioneRepository);
        transazioneViewModel = new ViewModelProvider(this, transazioneViewModelFactory).get(TransazioneViewModel.class);


        // Inizializza il RecyclerView
        RecyclerView recyclerViewTransazioni = findViewById(R.id.recyclerViewTransazioni);
        recyclerViewTransazioni.setLayoutManager(new LinearLayoutManager(this));
        TransazioneAdapter transazioneAdapter = new TransazioneAdapter();
        recyclerViewTransazioni.setAdapter(transazioneAdapter);

        transazioneViewModel.getTransazioniByCategoriaId(categoriaId).observe(this, transazioni -> {
            if (transazioni != null) {
                transazioneAdapter.setTransazioni(transazioni);
            }
        });

        transazioneAdapter.setOnTransazioneClickListener(transazione -> {
            Intent intent = new Intent(this, GestisciTransazioneActivity.class);
            intent.putExtra("TRANSAZIONE_ID", transazione.getId()); // Passa l'ID della transazione
            startActivity(intent);
        });

        indietroButton = findViewById(R.id.button_indietro);
        indietroButton.setOnClickListener(v -> {
            finish();
        });
    }
}
