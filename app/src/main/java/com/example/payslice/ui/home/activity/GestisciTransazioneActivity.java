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
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.adapter.CategoriaAdapter;
import com.example.payslice.model.Categoria;
import com.example.payslice.model.Conto;
import com.example.payslice.model.Transazione;
import com.example.payslice.repository.CategoriaRepository;
import com.example.payslice.repository.ContoRepository;
import com.example.payslice.repository.TransazioneRepository;
import com.example.payslice.ui.home.HomeActivity;
import com.example.payslice.ui.home.dialog.ConfermaCancellazioneTransazioneDialog;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModel;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModelFactory;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;
import com.example.payslice.util.LiveDataUtils;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class GestisciTransazioneActivity extends AppCompatActivity implements ConfermaCancellazioneTransazioneDialog.OnConfermaCancellazioneListener {

    private CategoriaViewModel categoriaViewModel;
    private TransazioneViewModel transazioneViewModel;
    private ContoViewModel contoViewModel;

    private TextView nuovoTextView, dataTextView;
    private EditText nomeEditText, importoEditText;
    private Spinner contoSpinner;
    private Button indietroButton, salvaButton;
    private ImageView cancellaTransazioneButton;

    private int categoriaSelezionataId = -1;
    private int contoIdSelezionato = -1;
    private int transazioneId;//

    private CategoriaAdapter adapter;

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

        cancellaTransazioneButton = findViewById(R.id.button_cestino);

        /// Controlla se è in modalità modifica o creazione
        Intent intent = getIntent();
        if(intent.hasExtra("TRANSAZIONE_ID")) {
            transazioneId = intent.getIntExtra("TRANSAZIONE_ID", 0);
            if (transazioneId != 0) {
                caricaDatiTransazione(transazioneId);
                cancellaTransazioneButton.setVisibility(View.VISIBLE);
                cancellaTransazioneButton.setOnClickListener(v -> {
                    showConfermaCancellazioneTransazioneDialog(transazioneId);
                });
            }
        } else cancellaTransazioneButton.setVisibility(View.GONE);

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

        adapter = new CategoriaAdapter(categoria -> {
            categoriaSelezionataId = categoria.getId(); // Memorizza l'ID della categoria selezionata
        }, true);
        recyclerView.setAdapter(adapter);

        categoriaViewModel.getCategorieByTipo("spesa");

        // Osserva i cambiamenti nelle categorie
        categoriaViewModel.getCategorie().observe(this, categorie -> {
            if (categorie != null) {
                adapter.setCategorie(categorie);  // Imposta le categorie nel RecyclerView
            }
        });

        aggiungiSpesaButton.setOnClickListener(v -> categoriaViewModel.getCategorieByTipo("spesa"));
        aggiungiEntrataButton.setOnClickListener(v -> categoriaViewModel.getCategorieByTipo("entrata"));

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
            Intent intentBack = new Intent(GestisciTransazioneActivity.this, HomeActivity.class);
            startActivity(intentBack);
            finish();
        });
        // Bottone salva
        salvaButton = findViewById(R.id.button_salva);
        salvaButton.setOnClickListener(v -> salvaTransazione(transazioneId));
    }

    private void salvaTransazione(int transazioneId) {
        String nome = nomeEditText.getText().toString().trim();
        String importoStr = importoEditText.getText().toString().trim();
        double nuovoImporto = Double.parseDouble(importoStr);
        Date dataSelezionata = transazioneViewModel.getDataTransazione().getValue();

        if (nome.isEmpty() || importoStr.isEmpty() || categoriaSelezionataId == -1 || contoIdSelezionato == -1) {
            Log.e("ERROR", "ORA ESEGUO IL LOG!");
            Toast.makeText(this, "Per favore, compila tutti i campi.", Toast.LENGTH_SHORT).show();
            Log.e("ERROR", "ORA ESCO!");
            return;
        }

        if (transazioneId != 0) {
            // Recupera i dati della transazione esistente
            transazioneViewModel.getTransazioneById(transazioneId).observe(this, transazioneEsistente -> {
                if (transazioneEsistente != null) {
                    double vecchioImporto = transazioneEsistente.getImporto();
                    double differenzaImporto = nuovoImporto - vecchioImporto;
                    int vecchiaCategoriaId = transazioneEsistente.getCategoriaId();
                    int vecchioContoId = transazioneEsistente.getContoId();

                    // Creazione della nuova transazione aggiornata
                    Transazione transazione = new Transazione();
                    transazione.setId(transazioneId);
                    transazione.setNome(nome);
                    transazione.setImporto(nuovoImporto);
                    transazione.setCategoriaId(categoriaSelezionataId);
                    transazione.setContoId(contoIdSelezionato);
                    transazione.setData(dataSelezionata);

                    LiveData<Categoria> categoriaLiveData = categoriaViewModel.getCategoriaById(categoriaSelezionataId);
                    LiveDataUtils.observeOnce(categoriaLiveData, this, categoria -> {
                        if (categoria != null) {
                            boolean isEntrata = categoria.getTipo().equalsIgnoreCase("entrata");
                            transazione.setTipo(categoria.getTipo());

                            transazioneViewModel.update(transazione);

                            // Se il conto è cambiato, ripristina il vecchio saldo e aggiorna il nuovo conto
                            if (vecchiaCategoriaId != categoriaSelezionataId) {
                                categoriaViewModel.aggiornaImportoCategoria(vecchiaCategoriaId, -vecchioImporto); // Ripristina saldo vecchio conto
                                categoriaViewModel.aggiornaImportoCategoria(categoriaSelezionataId, nuovoImporto); // Aggiorna saldo nuovo conto
                            } else {
                                // Se il conto è lo stesso, aggiorna solo la differenza dell'importo
                                categoriaViewModel.aggiornaImportoCategoria(categoriaSelezionataId, differenzaImporto);
                            }

                            // Se il conto è cambiato, ripristina il vecchio saldo e aggiorna il nuovo conto
                            if (vecchioContoId != contoIdSelezionato) {
                                contoViewModel.aggiornaSaldoConto(vecchioContoId, -vecchioImporto, isEntrata); // Ripristina saldo vecchio conto
                                contoViewModel.aggiornaSaldoConto(contoIdSelezionato, nuovoImporto, isEntrata); // Aggiorna saldo nuovo conto
                            } else {
                                // Se il conto è lo stesso, aggiorna solo la differenza dell'importo
                                contoViewModel.aggiornaSaldoConto(contoIdSelezionato, differenzaImporto, isEntrata);
                            }
                            finish();
                        }
                    });
                }
            });
        } else {
            // Caso di nuova transazione
            Transazione transazione = new Transazione();
            transazione.setNome(nome);
            transazione.setImporto(nuovoImporto);
            transazione.setCategoriaId(categoriaSelezionataId);
            transazione.setContoId(contoIdSelezionato);
            transazione.setData(dataSelezionata);

            LiveData<Categoria> categoriaLiveData = categoriaViewModel.getCategoriaById(categoriaSelezionataId);
            LiveDataUtils.observeOnce(categoriaLiveData, this, categoria -> {
                if (categoria != null) {
                    boolean isEntrata = categoria.getTipo().equalsIgnoreCase("entrata");
                    transazione.setTipo(categoria.getTipo());

                    transazioneViewModel.insert(transazione);

                    categoriaViewModel.aggiornaImportoCategoria(categoriaSelezionataId, nuovoImporto);
                    contoViewModel.aggiornaSaldoConto(contoIdSelezionato, nuovoImporto, isEntrata);

                    // Termina l'attività
                    finish();
                }
            });
        }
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

                categoriaSelezionataId = transazione.getCategoriaId();
                contoIdSelezionato =  transazione.getContoId();

                categoriaViewModel.getCategorie().observe(this, categorie -> {
                    if (categorie != null) {
                        for (Categoria categoria : categorie) {
                            if (categoria.getId() == categoriaSelezionataId) {
                                adapter.setCategoriaSelezionata(categoria.getId());
                                break;
                            }
                        }
                    }
                });
                contoViewModel.getConti().observe(this, conti -> {
                    if (conti != null) {
                        for (int i = 0; i < conti.size(); i++) {
                            if (conti.get(i).getId() == contoIdSelezionato) {
                                contoSpinner.setSelection(i);
                                break;
                            }
                        }
                    }
                });
            }
        });
    }

    private void mostraDatePicker() {
        Calendar calendar = Calendar.getInstance();
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(year, month, dayOfMonth); // Imposta la data selezionata

                    // Aggiorna il ViewModel con la data selezionata
                    transazioneViewModel.setDataTransazione(calendar.getTime());

                    // Aggiorna la TextView
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    String dataFormattata = sdf.format(calendar.getTime());
                    dataTextView.setText(dataFormattata);
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));

        datePickerDialog.show();
    }

    private void showConfermaCancellazioneTransazioneDialog(int transazioneId) {
        // Crea e mostra il DialogFragment passando l'ID della transazione
        ConfermaCancellazioneTransazioneDialog dialog = ConfermaCancellazioneTransazioneDialog.newInstance(transazioneId);
        dialog.show(getSupportFragmentManager(), "delete_confirmation");
    }

    // Metodo per ricevere la conferma dal dialogo
    @Override
    public void onConfermaCancellazione(int transazioneId) {
        transazioneViewModel.getTransazioneById(transazioneId).observe(this, transazione -> {
            if (transazione != null) {
                double importo = transazione.getImporto();
                int categoriaId = transazione.getCategoriaId();
                int contoId = transazione.getContoId();

                LiveData<Categoria> categoriaLiveData = categoriaViewModel.getCategoriaById(categoriaId);
                LiveDataUtils.observeOnce(categoriaLiveData, this, categoria -> {
                    if (categoria != null) {
                        boolean isEntrata = categoria.getTipo().equalsIgnoreCase("entrata");

                        categoriaViewModel.aggiornaImportoCategoria(categoriaId, -importo);
                        contoViewModel.aggiornaSaldoConto(contoId, -importo, isEntrata);

                        // Elimina la transazione dopo aver aggiornato il saldo
                        transazioneViewModel.deleteTransazioneById(transazioneId);

                        finish(); // Torna alla schermata principale
                    }
                });
            }
        });
        finish(); // Torna al fragment principale
    }
}