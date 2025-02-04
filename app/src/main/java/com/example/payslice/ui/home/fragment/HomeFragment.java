package com.example.payslice.ui.home.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;

import com.example.payslice.adapter.TransazioneAdapter;
import com.example.payslice.repository.conto.ContoRepository;
import com.example.payslice.repository.conto.TransazioneRepository;
import com.example.payslice.ui.home.activity.GestisciTransazioneActivity;
import com.example.payslice.ui.home.activity.ProfiloActivity;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;

import java.util.Locale;

public class HomeFragment extends Fragment {

    private TransazioneViewModel transazioneViewModel;
    private ContoViewModel contoViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Inizializza il ViewModel e Repository
        TransazioneRepository transazioneRepository = new TransazioneRepository(getContext());
        TransazioneViewModelFactory factory = new TransazioneViewModelFactory(transazioneRepository);
        transazioneViewModel = new ViewModelProvider(this, factory).get(TransazioneViewModel.class);

        ///////////////////////////////////
        ContoRepository contoRepository = new ContoRepository(requireContext());
        ContoViewModelFactory contoFactory = new ContoViewModelFactory(contoRepository);
        contoViewModel = new ViewModelProvider(this, contoFactory).get(ContoViewModel.class);

        // Imposta RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView_transazioni_home);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        TextView totaleTextView = view.findViewById(R.id.totaleValore_in_home);

        contoViewModel.getConti().observe(getViewLifecycleOwner(), conti -> {
            double totale = contoViewModel.getTotaleConsiderato();
            String totaleFormatted = String.format(Locale.getDefault(), "%.2f", totale);
            totaleTextView.setText(totaleFormatted);
        });
        ////////////////////////////////////

        TransazioneAdapter adapter = new TransazioneAdapter();
        recyclerView.setAdapter(adapter);

        // Carica le transazioni di tipo "spesa" di default
        transazioneViewModel.loadTransazioni("spesa");

        adapter.setOnTransazioneClickListener(transazione -> {
            Intent intent = new Intent(getContext(), GestisciTransazioneActivity.class);
            intent.putExtra("TRANSAZIONE_ID", transazione.getId()); // Passa l'ID della transazione
            startActivity(intent);
        });

        transazioneViewModel.getTransazioniConBadge().observe(getViewLifecycleOwner(), adapter::setTransazioni);

        // Gestisci il click dei bottoni per caricare le transazioni per tipo
        Button spesaButton = view.findViewById(R.id.button_spesaHome);
        Button entrataButton = view.findViewById(R.id.button_entrataHome);

        spesaButton.setOnClickListener(v -> transazioneViewModel.loadTransazioni("spesa"));
        entrataButton.setOnClickListener(v -> transazioneViewModel.loadTransazioni("entrata"));

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView profiloButton = view.findViewById(R.id.button_profilo);
        Button aggiungiTransazioneButton = view.findViewById(R.id.button_aggiungiTransazione);

        Button aggiungiSpesaButton = view.findViewById(R.id.button_spesaHome);
        Button aggiungiEntrataButton = view.findViewById(R.id.button_entrataHome);

        aggiungiSpesaButton.setOnClickListener(v -> transazioneViewModel.loadTransazioni("spesa"));
        aggiungiEntrataButton.setOnClickListener(v -> transazioneViewModel.loadTransazioni("entrata"));

        profiloButton.setOnClickListener(v -> {
                Intent intent = new Intent(getContext(), ProfiloActivity.class);
                startActivity(intent);
        });

        aggiungiTransazioneButton.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), GestisciTransazioneActivity.class);
            startActivity(intent);
        });
    }
}