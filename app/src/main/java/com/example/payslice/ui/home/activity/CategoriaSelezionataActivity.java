package com.example.payslice.ui.home.activity;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.adapter.TransazioneAdapter;
import com.example.payslice.repository.conto.TransazioneRepository;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;

public class CategoriaSelezionataActivity extends AppCompatActivity {

    private TransazioneViewModel transazioneViewModel;
    private TransazioneAdapter transazioneAdapter;
    private RecyclerView recyclerViewTransazioni;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_categoria_selezionata);

        // Recupera l'ID della categoria dall'Intent
        int categoriaId = getIntent().getIntExtra("CATEGORIA_ID", -1);

        // Inizializza il RecyclerView
        recyclerViewTransazioni = findViewById(R.id.recyclerViewTransazioni);
        recyclerViewTransazioni.setLayoutManager(new LinearLayoutManager(this));
        transazioneAdapter = new TransazioneAdapter();
        recyclerViewTransazioni.setAdapter(transazioneAdapter);

        // Inizializza il ViewModel e il Repository
        TransazioneRepository transazioneRepository = new TransazioneRepository(getApplicationContext());
        TransazioneViewModelFactory factory = new TransazioneViewModelFactory(transazioneRepository);
        transazioneViewModel = new ViewModelProvider(this, factory).get(TransazioneViewModel.class);

        // Se l'ID della categoria è valido, carica le transazioni
        if (categoriaId != -1) {
            caricaTransazioni(categoriaId);
        }
    }

    public void tornaIndietro(View view) {
        finish(); // Chiude l'Activity e torna alla schermata precedente
    }


    private void caricaTransazioni(int categoriaId) {
        transazioneViewModel.getTransazioniByCategoriaId(categoriaId).observe(this, transazioni -> {
            if (transazioni != null) {
                transazioneAdapter.setTransazioni(transazioni);
            }
        });
    }
}
