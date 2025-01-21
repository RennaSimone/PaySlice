package com.example.payslice.ui.home.activity;

import android.content.Intent;
import android.os.Bundle;

import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.R;
import com.example.payslice.model.Conto;
import com.example.payslice.repository.conto.ContoRepository;
import com.example.payslice.ui.home.dialog.ConfermaCancellazioneContoDialog;
import com.example.payslice.ui.home.dialog.ConfermaLogoutDialog;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;

public class ModificaContoActivity extends AppCompatActivity implements ConfermaCancellazioneContoDialog.OnConfermaCancellazioneListener{

    private EditText nomeEditText;
    private EditText importoEditText;
    private Switch inTotaleSwitch;
    private Button salvaButton, indietroButton;
    private int contoId;

    private ContoViewModel contoViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modifica_conto);

        // Imposta il ViewModel per interagire con il repository
        ContoRepository contoRepository = new ContoRepository(this);
        ContoViewModelFactory factory = new ContoViewModelFactory(contoRepository);
        contoViewModel = new ViewModelProvider(this, factory).get(ContoViewModel.class);

        // Controlla se è in modalità modifica o creazione
        Intent intent = getIntent();
        if (intent.hasExtra("CONTO_ID")) {
            contoId = intent.getIntExtra("CONTO_ID", -1);
            if (contoId != -1)
                caricaDatiConto(contoId);
        }

        nomeEditText = findViewById(R.id.editText_nomeConto);
        importoEditText = findViewById(R.id.importo_conto);
        inTotaleSwitch = findViewById(R.id.switch_inserisiInTotale);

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

        // Bottone salva
        salvaButton = findViewById(R.id.button_salva);
        salvaButton.setOnClickListener(v -> salvaConto(contoId));
    }

    // Metodo per salvare un nuovo conto
    private void salvaConto(int contoId) {
        String nome = nomeEditText.getText().toString().trim();
        String importoStr = importoEditText.getText().toString().trim();

        if (nome.isEmpty() || importoStr.isEmpty()) {
            // Mostra un messaggio di errore se i campi sono vuoti
            Toast.makeText(this, "Per favore, compila tutti i campi.", Toast.LENGTH_SHORT).show();
            return;
        }

        double importo = Double.parseDouble(importoStr);
        boolean inTotale = inTotaleSwitch.isChecked();

        // Verifica se è stato passato un ID per modificare un conto esistente
        if (contoId != -1) {
            // Modifica il conto esistente
            Conto contoEsistente = new Conto();

            contoEsistente.setId(contoId);
            contoEsistente.setNome(nome);
            contoEsistente.setImporto(importo);
            contoEsistente.setInTotale(inTotale);

            contoViewModel.updateConto(contoEsistente);
        } else {
            // Crea un nuovo conto
            Conto nuovoConto = new Conto();
            nuovoConto.setNome(nome);
            nuovoConto.setImporto(importo);
            nuovoConto.setInTotale(inTotale);

            contoViewModel.insertConto(nuovoConto);
        }

        // Torna indietro alla schermata principale (ContiFragment)
        finish();
    }

    // Metodo per caricare i dati di un conto esistente (modifica)
    private void caricaDatiConto(int contoId) {
        contoViewModel.getContoById(contoId).observe(this, conto -> {
            if (conto != null) {
                nomeEditText.setText(conto.getNome());
                importoEditText.setText(String.valueOf(conto.getImporto()));
                inTotaleSwitch.setChecked(conto.getInTotale());
            }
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
        contoViewModel.deleteContoById(contoId); // Chiamata al ViewModel
        finish(); // Torna al fragment principale
    }
}