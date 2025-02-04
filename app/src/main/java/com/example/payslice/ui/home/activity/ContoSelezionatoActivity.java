package com.example.payslice.ui.home.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.adapter.TransazioneAdapter;
import com.example.payslice.repository.conto.TransazioneRepository;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;

public class ContoSelezionatoActivity extends AppCompatActivity {

    private TransazioneViewModel transazioneViewModel;


    private Button modificaButton, indietroButton;
    private int contoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conto_selezionato);

        Intent receivedIntent = getIntent();
        contoId = receivedIntent.getIntExtra("CONTO_ID", 0);

        TransazioneRepository transazioneRepository = new TransazioneRepository(getApplicationContext());
        TransazioneViewModelFactory factory = new TransazioneViewModelFactory(transazioneRepository);
        transazioneViewModel = new ViewModelProvider(this, factory).get(TransazioneViewModel.class);

        RecyclerView recyclerViewTransazioni = findViewById(R.id.recyclerViewTransazioni);
        recyclerViewTransazioni.setLayoutManager(new LinearLayoutManager(this));
        TransazioneAdapter transazioneAdapter = new TransazioneAdapter();
        recyclerViewTransazioni.setAdapter(transazioneAdapter);

        transazioneViewModel.getTransazioniByContoId(contoId).observe(this, transazioni -> {
            if (transazioni != null) {
                transazioneAdapter.setTransazioni(transazioni);
            }
        });

        // Bottone indietro
        indietroButton = findViewById(R.id.button_indietro);
        indietroButton.setOnClickListener(v -> {
            finish();
        });

        modificaButton = findViewById(R.id.button_modifica);
        modificaButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, GestisciContoActivity.class);
            intent.putExtra("CONTO_ID", contoId); // Passa l'ID del conto
            startActivity(intent);
        });
    }
}