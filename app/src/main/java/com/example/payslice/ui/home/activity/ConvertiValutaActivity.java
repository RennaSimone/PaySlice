package com.example.payslice.ui.home.activity;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.payslice.R;
import com.example.payslice.api.ECBApiService;
import com.example.payslice.model.ExchangeRates;
import com.example.payslice.model.Rate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

public class ConvertiValutaActivity extends AppCompatActivity {

    private EditText editTextAmount;
    private Spinner spinnerFromCurrency, spinnerToCurrency;
    private TextView textViewResult, textViewLastUpdate;
    private Button buttonConvert, buttonIndietro;
    private static final String BASE_URL = "https://www.ecb.europa.eu/";
    private Map<String, Double> exchangeRatesMap = new HashMap<>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pick_a_currency);

        // Nasconde la ActionBar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Inizializza UI
        editTextAmount = findViewById(R.id.editText_amount);
        spinnerFromCurrency = findViewById(R.id.spinner_from_currency);
        spinnerToCurrency = findViewById(R.id.spinner_to_currency);
        textViewResult = findViewById(R.id.textView_result);
        textViewLastUpdate = findViewById(R.id.textView_last_update);
        buttonConvert = findViewById(R.id.button_convert);
        buttonIndietro = findViewById(R.id.button_indietro);

        // Recupera i tassi di cambio dall'API
        fetchExchangeRates();

        // Click sul bottone di conversione
        buttonConvert.setOnClickListener(v -> convertCurrency());

        // Click sul bottone "Indietro"
        buttonIndietro.setOnClickListener(v -> finish()); // Chiude l'Activity
    }

    private void fetchExchangeRates() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(SimpleXmlConverterFactory.create())
                .build();

        ECBApiService service = retrofit.create(ECBApiService.class);
        service.getExchangeRates().enqueue(new Callback<ExchangeRates>() {
            @Override
            public void onResponse(Call<ExchangeRates> call, Response<ExchangeRates> response) {
                if (response.isSuccessful() && response.body() != null) {
                    String lastUpdate = response.body().getCubeWrapper().getTimeCube().getTime();
                    List<Rate> rates = response.body().getCubeWrapper().getTimeCube().getRates();

                    exchangeRatesMap.clear();
                    exchangeRatesMap.put("Euro (€)", 1.0); // L'Euro è il riferimento base

                    exchangeRatesMap.put("Euro (€)", 1.0); // L'Euro è il riferimento base

                    for (Rate rate : rates) {
                        switch (rate.getCurrency()) {
                            case "USD":
                                exchangeRatesMap.put("Dollaro USA ($)", (double) rate.getRate());  // Conversione a double
                                break;
                            case "GBP":
                                exchangeRatesMap.put("Sterlina (£)", (double) rate.getRate());  // Conversione a double
                                break;
                            case "JPY":
                                exchangeRatesMap.put("Yen giapponese (¥)", (double) rate.getRate());  // Conversione a double
                                break;
                            case "CHF":
                                exchangeRatesMap.put("Franco svizzero (CHF)", (double) rate.getRate());  // Conversione a double
                                break;
                        }
                    }


                    textViewLastUpdate.setText("Ultimo aggiornamento: " + lastUpdate);

                } else {
                    Toast.makeText(ConvertiValutaActivity.this, "Errore nel caricamento dei dati", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ExchangeRates> call, Throwable t) {
                Toast.makeText(ConvertiValutaActivity.this, "Connessione fallita", Toast.LENGTH_SHORT).show();
                Log.e("API_FAILURE", "Errore nella chiamata API", t);
            }
        });
    }

    private void convertCurrency() {
        String fromCurrency = spinnerFromCurrency.getSelectedItem().toString();
        String toCurrency = spinnerToCurrency.getSelectedItem().toString();
        String amountStr = editTextAmount.getText().toString();

        if (amountStr.isEmpty()) {
            Toast.makeText(this, "Inserisci un importo valido", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!exchangeRatesMap.containsKey(fromCurrency) || !exchangeRatesMap.containsKey(toCurrency)) {
            Toast.makeText(this, "Tasso di cambio non disponibile", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);
        double fromRate = exchangeRatesMap.get(fromCurrency);
        double toRate = exchangeRatesMap.get(toCurrency);

        double result = (amount / fromRate) * toRate;
        textViewResult.setText(String.format("Risultato: %.2f %s", result, toCurrency));
    }
}
