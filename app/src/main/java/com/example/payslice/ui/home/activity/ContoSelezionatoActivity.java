package com.example.payslice.ui.home.activity;

import static androidx.test.InstrumentationRegistry.getContext;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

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
import com.example.payslice.model.Conto;
import com.example.payslice.repository.conto.ContoRepository;
import com.example.payslice.repository.conto.TransazioneRepository;
import com.example.payslice.ui.home.dialog.ConfermaCancellazioneContoDialog;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;

import java.util.Locale;

public class ContoSelezionatoActivity extends AppCompatActivity implements ConfermaCancellazioneContoDialog.OnConfermaCancellazioneListener {

    private TransazioneViewModel transazioneViewModel;
    private ContoViewModel contoViewModel;

    private TextView textViewNomeConto, textViewSaldo;
    private Button modificaButton, indietroButton;
    private int contoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conto_selezionato);

        ContoRepository contoRepository = new ContoRepository(this);
        ContoViewModelFactory contoViewModelFactory = new ContoViewModelFactory(contoRepository);
        contoViewModel = new ViewModelProvider(this, contoViewModelFactory).get(ContoViewModel.class);

        Intent receivedIntent = getIntent();
        contoId = receivedIntent.getIntExtra("CONTO_ID", 0);

        textViewNomeConto = findViewById(R.id.textView_NomeConto);
        textViewSaldo = findViewById(R.id.importo_conto);

        contoViewModel.getContoById(contoId).observe(this, conto -> {
            if (conto != null) {
                textViewNomeConto.setText(conto.getNome());
                textViewSaldo.setText(String.format(Locale.getDefault(), "€ %.2f", conto.getImporto()));
            }
        });

        TransazioneRepository transazioneRepository = new TransazioneRepository(getApplicationContext());
        TransazioneViewModelFactory transazioneViewModelFactory = new TransazioneViewModelFactory(transazioneRepository);
        transazioneViewModel = new ViewModelProvider(this, transazioneViewModelFactory).get(TransazioneViewModel.class);

        RecyclerView recyclerViewTransazioni = findViewById(R.id.recyclerViewTransazioni);
        recyclerViewTransazioni.setLayoutManager(new LinearLayoutManager(this));
        TransazioneAdapter transazioneAdapter = new TransazioneAdapter();
        recyclerViewTransazioni.setAdapter(transazioneAdapter);

        transazioneViewModel.getTransazioniByContoId(contoId).observe(this, transazioni -> {
            if (transazioni != null) {
                transazioneAdapter.setTransazioni(transazioni);
            }
        });

        transazioneAdapter.setOnTransazioneClickListener(transazione -> {
            Intent intent = new Intent(this, GestisciTransazioneActivity.class);
            intent.putExtra("TRANSAZIONE_ID", transazione.getId()); // Passa l'ID della transazione
            startActivity(intent);
        });

        // Bottone cancella conto
        ImageView cancellaContoButton = findViewById(R.id.button_cestino);
        cancellaContoButton.setOnClickListener(v -> {
            showConfermaCancellazioneContoDialog(contoId);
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

    private void showConfermaCancellazioneContoDialog(int contoId) {
        // Crea e mostra il DialogFragment passando l'ID del conto
        ConfermaCancellazioneContoDialog dialog = ConfermaCancellazioneContoDialog.newInstance(contoId);
        dialog.show(getSupportFragmentManager(), "delete_confirmation");
    }

    // Metodo per ricevere la conferma dal dialogo
    @Override
    public void onConfermaCancellazione(int contoId) {
        transazioneViewModel.eliminaTransazioniByContoId(contoId);
        contoViewModel.deleteContoById(contoId); // Chiamata al ViewModel
        finish(); // Torna al fragment principale
    }
}