package com.example.payslice.ui.home.activity;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;

import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.R;
import com.example.payslice.model.Conto;
import com.example.payslice.repository.ContoRepository;
import com.example.payslice.repository.TransazioneRepository;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;

public class GestisciContoActivity extends AppCompatActivity {

    private TextView nuovoTextView, nonModificabileTextView, testoPopup;
    private EditText nomeEditText, importoEditText;
    private Switch inTotaleSwitch;
    private Button salvaButton, indietroButton;
    private int contoId;

    private ContoViewModel contoViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestisci_conto);

        // Imposta il ViewModel per interagire con il repository
        ContoRepository contoRepository = new ContoRepository(this);
        ContoViewModelFactory factory = new ContoViewModelFactory(contoRepository);
        contoViewModel = new ViewModelProvider(this, factory).get(ContoViewModel.class);

        nonModificabileTextView = findViewById(R.id.non_modificabile);

        // Controlla se è in modalità modifica o creazione
        Intent intent = getIntent();
        if (intent.hasExtra("CONTO_ID")) {
            contoId = intent.getIntExtra("CONTO_ID", 0);
            if (contoId != 0) {
                caricaDatiConto(contoId);
                nonModificabileTextView.setVisibility(TextView.VISIBLE);
            }
        } else nonModificabileTextView.setVisibility(TextView.GONE);

        nuovoTextView = findViewById(R.id.textView_NomeOrNuovo_Conto);
        nomeEditText = findViewById(R.id.editText_nomeConto);
        importoEditText = findViewById(R.id.importo_conto);
        testoPopup = findViewById(R.id.testo_popup);

        if (contoId != 0) {
            importoEditText.setEnabled(false); // Disabilita la modifica
            importoEditText.setFocusable(false); // Evita che il campo venga selezionato
        }
        inTotaleSwitch = findViewById(R.id.switch_inserisiInTotale);

        ImageButton btnInfoImporto = findViewById(R.id.btnInfoImporto);
        btnInfoImporto.setOnClickListener(v -> {
            if (testoPopup.getVisibility() == View.VISIBLE) {
                testoPopup.setVisibility(View.INVISIBLE);
            } else {
                testoPopup.setVisibility(View.VISIBLE);
            }
        });

        // Bottone indietro
        indietroButton = findViewById(R.id.button_indietro);
        indietroButton.setOnClickListener(v -> {
            // Verifica se l'activity è stata avviata tramite MancanzaContoDialog (o altra logica)
            if (getIntent().getBooleanExtra("FROM_MANCANZA_CONTO_DIALOG", false)) {
                finish();
            } else {
                // Comportamento predefinito: torna indietro nel back stack
                super.onBackPressed();
            }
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
        if (contoId != 0) {
            // Modifica il conto esistente
            Conto contoEsistente = new Conto();

            contoEsistente.setId(contoId);
            contoEsistente.setNome(nome);
            contoEsistente.setImporto(importo);
            contoEsistente.setInTotale(inTotale);

            contoViewModel.updateConto(contoEsistente);
        } else {
            // Crea un nuovo conto
            Conto nuovoConto = new Conto(nome, importo, inTotale);
            contoViewModel.insertConto(nuovoConto);
        }

        // Torna indietro alla schermata principale (ContiFragment)
        finish();
    }

    // Metodo per caricare i dati di un conto esistente (modifica)
    private void caricaDatiConto(int contoId) {
        contoViewModel.getContoById(contoId).observe(this, conto -> {
            if (conto != null) {
                nuovoTextView.setText(conto.getNome());
                nomeEditText.setText(conto.getNome());
                importoEditText.setText(String.valueOf(conto.getImporto()));
                inTotaleSwitch.setChecked(conto.getInTotale());
            }
        });
    }

    @Override
    public void onBackPressed() {
        // Verifica se la navigazione proviene da un Fragment
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            // Se ci sono transazioni nel back stack, esegui il pop della transazione
            getSupportFragmentManager().popBackStack();
        } else {
            // Altrimenti, termina l'activity
            super.onBackPressed();
        }
    }
}