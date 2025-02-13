package com.example.payslice.ui.home.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.adapter.TransazioneAdapter;
import com.example.payslice.model.Transazione;
import com.example.payslice.model.User;
import com.example.payslice.repository.CategoriaRepository;
import com.example.payslice.repository.ContoRepository;
import com.example.payslice.repository.TransazioneRepository;
import com.example.payslice.ui.home.dialog.ConfermaCancellazioneContoDialog;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModel;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModelFactory;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;
import com.example.payslice.ui.welcome.viewmodel.UserViewModel;

import java.util.Locale;

public class ContoSelezionatoActivity extends AppCompatActivity implements ConfermaCancellazioneContoDialog.OnConfermaCancellazioneListener {

    private TransazioneViewModel transazioneViewModel;
    private ContoViewModel contoViewModel;
    private CategoriaViewModel categoriaViewModel;

    private TextView textViewNomeConto, textViewSaldo;
    private Button modificaButton, indietroButton;
    private int contoId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_conto_selezionato);
        UserViewModel userViewModel = new ViewModelProvider(this).get(UserViewModel.class);
        User user = userViewModel.getLoggedUser();

        ContoRepository contoRepository = new ContoRepository(getApplicationContext(), user.getIdToken());
        ContoViewModelFactory contoViewModelFactory = new ContoViewModelFactory(contoRepository);
        contoViewModel = new ViewModelProvider(this, contoViewModelFactory).get(ContoViewModel.class);

        CategoriaRepository categoriaRepository = new CategoriaRepository(getApplicationContext());
        CategoriaViewModelFactory categoriaFactory = new CategoriaViewModelFactory(categoriaRepository);
        categoriaViewModel = new ViewModelProvider(this, categoriaFactory).get(CategoriaViewModel.class);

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

        // Inizializza il ViewModel e Repository
        TransazioneRepository transazioneRepository = new TransazioneRepository(this, user.getIdToken());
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
        transazioneViewModel.getTransazioniByContoId(contoId).observe(this, transazioni -> {
            if (transazioni != null) {
                for (Transazione transazione : transazioni) {
                    int categoriaId = transazione.getCategoriaId(); // Ottieni l'ID della categoria
                    double importo = transazione.getImporto(); // Ottieni l'importo della transazione

                    // Aggiorna il saldo della categoria rimuovendo l'importo della transazione
                    categoriaViewModel.aggiornaImportoCategoria(categoriaId, -importo); // Sottrai l'importo dalla categoria
                }

                // Elimina le transazioni
                transazioneViewModel.eliminaTransazioniByContoId(contoId);
            }
        });
        contoViewModel.deleteContoById(contoId); // Chiamata al ViewModel
        finish(); // Torna al fragment principale
    }
}