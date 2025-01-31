package com.example.payslice.ui.home.activity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.adapter.CategoriaAdapter;
import com.example.payslice.model.Categoria;
import com.example.payslice.model.Conto;
import com.example.payslice.model.Transazione;
import com.example.payslice.repository.conto.CategoriaRepository;
import com.example.payslice.repository.conto.ContoRepository;
import com.example.payslice.repository.conto.TransazioneRepository;
import com.example.payslice.source.CategoriaDataSource;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModel;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModelFactory;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class GestisciTransazioneActivity extends AppCompatActivity {

    private CategoriaViewModel categoriaViewModel;
    private Button indietroButton, salvaButton;
    private TransazioneViewModel transazioneViewModel;
    private ContoViewModel contoViewModel;
    private int transazioneId;

    private TextView nuovoTextView, dataTextView;
    private EditText nomeEditText, importoEditText;
    private Spinner contoSpinner;

    private int categoriaSelezionataId = -1;
    private int contoIdSelezionato = -1;//

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gestisci_transazione);

        // Imposta il ViewModel per interagire con il repository
        TransazioneRepository transazioneRepository = new TransazioneRepository(getApplicationContext());
        TransazioneViewModelFactory factory = new TransazioneViewModelFactory(transazioneRepository);
        transazioneViewModel = new ViewModelProvider(this, factory).get(TransazioneViewModel.class);

        // Imposta CategoriaViewModel
        CategoriaRepository categoriaRepository = new CategoriaRepository(getApplicationContext());
        CategoriaViewModelFactory categoriaFactory = new CategoriaViewModelFactory(categoriaRepository);
        categoriaViewModel = new ViewModelProvider(this, categoriaFactory).get(CategoriaViewModel.class);

        ContoRepository contoRepository = new ContoRepository(getApplicationContext());
        ContoViewModelFactory contoFactory = new ContoViewModelFactory(contoRepository);
        contoViewModel = new ViewModelProvider(this, contoFactory).get(ContoViewModel.class);

        /// Controlla se è in modalità modifica o creazione
        Intent intent = getIntent();
        if(intent.hasExtra("TRANSAZIONE_ID")) {
            transazioneId = intent.getIntExtra("TRANSAZIONE_ID", 0);
            if (transazioneId != 0) {
                caricaDatiTransazione(transazioneId);
            }
        }

        nuovoTextView = findViewById(R.id.textView_NomeOrNuova_Transazione);
        nomeEditText = findViewById(R.id.editText_nomeTransazione);
        importoEditText = findViewById(R.id.importo_transazione);
        contoSpinner = findViewById(R.id.spinner_conto);
        dataTextView = findViewById(R.id.seleziona_data);

        Button aggiungiSpesaButton = findViewById(R.id.button_spesaTransazioni);
        Button aggiungiEntrataButton = findViewById(R.id.button_entrataTransazioni);

        // Imposta RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerViewCategorie);
        recyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        CategoriaAdapter adapter = new CategoriaAdapter(categoria -> {
            categoriaSelezionataId = categoria.getId(); // Memorizza l'ID della categoria selezionata
        }, true);
        recyclerView.setAdapter(adapter);

        categoriaViewModel.loadCategorie("spesa");

        // Osserva i cambiamenti nelle categorie
        categoriaViewModel.getCategorie().observe(this, categorie -> {
            if (categorie != null) {
                adapter.setCategorie(categorie);  // Imposta le categorie nel RecyclerView
            }
        });

        aggiungiSpesaButton.setOnClickListener(v -> categoriaViewModel.loadCategorie("spesa"));
        aggiungiEntrataButton.setOnClickListener(v -> categoriaViewModel.loadCategorie("entrata"));

        // Osserva i conti nel ViewModel
        contoViewModel.getConti().observe(this, conti -> {
            if (conti != null && !conti.isEmpty()) {
                ArrayAdapter<Conto> contoAdapter = new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item, conti);
                contoAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                contoSpinner.setAdapter(contoAdapter);
            }
        });

        contoSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Conto contoSelezionato = (Conto) parent.getItemAtPosition(position);
                contoIdSelezionato = contoSelezionato.getId(); // Salva l'ID del conto selezionato
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                contoIdSelezionato = -1; // Nessun conto selezionato
            }
        });

        // Gestisci la selezione della data
        dataTextView.setOnClickListener(v -> mostraDatePicker());

        // Bottone indietro
        indietroButton = findViewById(R.id.button_indietro);
        indietroButton.setOnClickListener(v -> {
            finish();
        });
        // Bottone salva
        salvaButton = findViewById(R.id.button_salva);
        salvaButton.setOnClickListener(v -> salvaTransazione(transazioneId));
    }

    private void salvaTransazione(int transazioneId) {
        String nome = nomeEditText.getText().toString().trim();
        String importoStr = importoEditText.getText().toString().trim();

        if (nome.isEmpty() || importoStr.isEmpty() || categoriaSelezionataId == -1 || contoIdSelezionato == -1 ) {
            Toast.makeText(this, "Per favore, compila tutti i campi.", Toast.LENGTH_SHORT).show();
            return;
        }

        // Crea una nuova transazione
        Transazione transazione = new Transazione();
        transazione.setNome(nome);
        transazione.setImporto(Double.parseDouble(importoStr));
        transazione.setCategoriaId(categoriaSelezionataId);
        transazione.setContoId(contoIdSelezionato);
        transazione.setData(transazioneViewModel.getDataTransazione().getValue());
//        transazione.setBadgeResId(categoriaViewModel.getBadgeFromIdCategoria(categoriaSelezionataId));

        // Associa la categoria selezionata
        transazioneViewModel.salvaCategoriaPerTransazione(transazione);

        if (transazioneId == 0) {
            transazioneViewModel.insert(transazione);
        } else {
            transazione.setId(transazioneId);
            transazioneViewModel.update(transazione);
        }

        finish();
    }

    // Metodo per caricare i dati di una transazione esistente (modifica)
    private void caricaDatiTransazione(int transazioneId) {
        transazioneViewModel.getTransazioneById(transazioneId).observe(this, transazione -> {
            if (transazione != null) {
                nuovoTextView.setText(transazione.getNome());
                nomeEditText.setText(transazione.getNome());
                importoEditText.setText(String.valueOf(transazione.getImporto()));
                if (transazione.getData() != null) {
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    dataTextView.setText(sdf.format(transazione.getData()));
                    transazioneViewModel.setDataTransazione(transazione.getData());  // Imposta la data nel ViewModel
                }
            }
        });
    }

    private void mostraDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    Calendar selectedCalendar = Calendar.getInstance();
                    selectedCalendar.set(year, month, dayOfMonth);
                    transazioneViewModel.setDataTransazione(selectedCalendar.getTime());  // Salva la data nel ViewModel
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.show();
    }
}