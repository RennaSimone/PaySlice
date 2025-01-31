package com.example.payslice.ui.welcome.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.adapter.ExchangeRateAdapter;
import com.example.payslice.api.ECBApiService;
import com.example.payslice.model.ExchangeRate;
import com.example.payslice.model.ExchangeRates;
import com.example.payslice.model.Rate;
import com.example.payslice.ui.home.HomeActivity;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

public class PickACurrencyFragment extends Fragment {
    private RecyclerView recyclerView;
    private ExchangeRateAdapter adapter;
    private List<ExchangeRate> exchangeRates = new ArrayList<>();
    private static final String BASE_URL = "https://www.ecb.europa.eu/";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Infla il layout del fragment
        return inflater.inflate(R.layout.fragment_pick_a_currency, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        TextView lastUpdateTextView = view.findViewById(R.id.textView_last_update);

        // Configurazione del RecyclerView
        recyclerView = view.findViewById(R.id.recyclerView_exchange_rates);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Configura l'adapter con una lista vuota
        adapter = new ExchangeRateAdapter(exchangeRates);
        recyclerView.setAdapter(adapter);

        // Recupera i dati delle valute
        fetchExchangeRates();

        Button button = view.findViewById(R.id.button_confirm_currency);

        button.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), HomeActivity.class);
            startActivity(intent);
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
                    String lastUpdate = response.body().getCubeWrapper().getTimeCube().getTime();
                    List<Rate> rates = response.body().getCubeWrapper().getTimeCube().getRates();

                    exchangeRates.clear();
                    for (Rate rate : rates) {
                        if (rate.getCurrency().equals("USD") ||
                                rate.getCurrency().equals("GBP") ||
                                rate.getCurrency().equals("JPY") ||
                                rate.getCurrency().equals("CHF")) {

                            exchangeRates.add(new ExchangeRate(rate.getCurrency(), rate.getRate()));
                        }
                    }
                    adapter.notifyDataSetChanged();

                    // ✅ Aggiorna il TextView con la data dell'ultimo aggiornamento
                    TextView lastUpdateTextView = getView().findViewById(R.id.textView_last_update);
                    lastUpdateTextView.setText("Ultimo aggiornamento: " + lastUpdate);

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


}
