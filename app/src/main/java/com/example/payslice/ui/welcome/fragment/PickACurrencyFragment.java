package com.example.payslice.ui.welcome.fragment;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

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

public class PickACurrencyFragment extends Fragment {

    private EditText editTextAmount;
    private Spinner spinnerFromCurrency, spinnerToCurrency;
    private TextView textViewResult, textViewLastUpdate;
    private Button buttonConvert;
    private static final String BASE_URL = "https://www.ecb.europa.eu/";
    private Map<String, Double> exchangeRatesMap = new HashMap<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.activity_pick_a_currency, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        editTextAmount = view.findViewById(R.id.editText_amount);
        spinnerFromCurrency = view.findViewById(R.id.spinner_from_currency);
        spinnerToCurrency = view.findViewById(R.id.spinner_to_currency);
        textViewResult = view.findViewById(R.id.textView_result);
        textViewLastUpdate = view.findViewById(R.id.textView_last_update);
        buttonConvert = view.findViewById(R.id.button_convert);
        Button buttonIndietro = view.findViewById(R.id.button_indietro); // Nuovo bottone Indietro

        // Recupera i tassi di cambio dall'API
        fetchExchangeRates();

        // Click sul bottone di conversione
        buttonConvert.setOnClickListener(v -> convertCurrency());

        // Click sul bottone "Indietro"
        buttonIndietro.setOnClickListener(v -> {
            requireActivity().onBackPressed(); // Torna alla schermata precedente
        });
    }


    private void fetchExchangeRates() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(SimpleXmlConverterFactory.create())
                .build();

        ECBApiService service = retrofit.create(ECBApiService.class);
        service.getExchangeRates().enqueue(new Callback<ExchangeRates>() {
            @Override
            public void onResponse(@NonNull Call<ExchangeRates> call, @NonNull Response<ExchangeRates> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Log.d("API_RAW_RESPONSE", "Risposta ricevuta dall'API!");

                    if (response.body().getCubeWrapper() == null || response.body().getCubeWrapper().getTimeCube() == null) {
                        Log.e("API_ERROR", "Dati nulli ricevuti dall'API");
                        Toast.makeText(getContext(), "Errore nel caricamento dei dati", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    // Recupero della data dell'ultimo aggiornamento
                    String lastUpdate = response.body().getCubeWrapper().getTimeCube().getTime();
                    List<Rate> rates = response.body().getCubeWrapper().getTimeCube().getRates();

                    Log.d("API_PARSED", "Ultimo aggiornamento: " + lastUpdate);

                    if (rates == null || rates.isEmpty()) {
                        Log.e("API_ERROR", "Nessun tasso di cambio ricevuto");
                        Toast.makeText(getContext(), "Nessun dato disponibile", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    exchangeRatesMap.clear();
                    exchangeRatesMap.put("Euro (€)", 1.0); // L'Euro è il riferimento base

                    for (Rate rate : rates) {
                        Log.d("API_PARSED", "Currency: " + rate.getCurrency() + ", Rate: " + rate.getRate());
                        switch (rate.getCurrency()) {
                            case "USD":
                                exchangeRatesMap.put("Dollaro USA ($)", (double) rate.getRate());
                                break;
                            case "GBP":
                                exchangeRatesMap.put("Sterlina (£)", (double) rate.getRate());
                                break;
                            case "JPY":
                                exchangeRatesMap.put("Yen giapponese (¥)", (double) rate.getRate());
                                break;
                            case "CHF":
                                exchangeRatesMap.put("Franco svizzero (CHF)", (double) rate.getRate());
                                break;
                        }
                    }

                    textViewLastUpdate.setText("Ultimo aggiornamento: " + lastUpdate);

                } else {
                    Log.e("API_ERROR", "Errore nel caricamento dei dati");
                    Toast.makeText(getContext(), "Errore nel caricamento dei dati", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(@NonNull Call<ExchangeRates> call, @NonNull Throwable t) {
                Log.e("API_FAILURE", "Errore nella chiamata API", t);
                Toast.makeText(getContext(), "Connessione fallita", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void convertCurrency() {
        String fromCurrency = spinnerFromCurrency.getSelectedItem().toString();
        String toCurrency = spinnerToCurrency.getSelectedItem().toString();
        String amountStr = editTextAmount.getText().toString();

        if (amountStr.isEmpty()) {
            Toast.makeText(getContext(), "Inserisci un importo valido", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!exchangeRatesMap.containsKey(fromCurrency) || !exchangeRatesMap.containsKey(toCurrency)) {
            Toast.makeText(getContext(), "Tasso di cambio non disponibile", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);
        double fromRate = exchangeRatesMap.get(fromCurrency);
        double toRate = exchangeRatesMap.get(toCurrency);

        double result = (amount / fromRate) * toRate;
        textViewResult.setText(String.format("Risultato: %.2f %s", result, toCurrency));
    }
}
