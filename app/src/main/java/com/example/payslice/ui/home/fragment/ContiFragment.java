package com.example.payslice.ui.home.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.adapter.ContoAdapter;
import com.example.payslice.ui.home.activity.ModificaContoActivity;
import com.example.payslice.ui.home.profilo.ProfiloActivity;
import com.example.payslice.ui.home.viewModel.ContiViewModel;

import java.util.ArrayList;

public class ContiFragment extends Fragment {

    private ContiViewModel contiViewModel; // Il ViewModel per la gestione dei dati
    private TextView textTotale; // TextView per mostrare il totale degli importi
    private RecyclerView recyclerView; // RecyclerView per i conti
    private ContoAdapter contoAdapter; // Adapter per il RecyclerView

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflata il layout del Fragment
        View root = inflater.inflate(R.layout.fragment_conti, container, false);

        // Inizializza il TextView per il totale
        textTotale = root.findViewById(R.id.importo_in_conti);

        // Inizializza la RecyclerView
        recyclerView = root.findViewById(R.id.recyclerViewConti);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Crea l'Adapter per la RecyclerView
        contoAdapter = new ContoAdapter(new ArrayList<>());
        recyclerView.setAdapter(contoAdapter);

        // Inizializza il ViewModel
        contiViewModel = new ViewModelProvider(this).get(ContiViewModel.class);

        // Osserva i dati dei conti e aggiorna la UI
        contiViewModel.getConti().observe(getViewLifecycleOwner(), conti -> {
            // Aggiorna l'Adapter del RecyclerView
            contoAdapter.setConti(conti);

            // Calcola il totale e aggiorna il TextView
            double totaleConsiderato = contiViewModel.getTotaleConsiderato();
            textTotale.setText(String.valueOf(totaleConsiderato));
        });

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button aggiungiConto = view.findViewById(R.id.button_aggiungiConto);

        aggiungiConto.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), ModificaContoActivity.class);
            startActivity(intent);
        });
    }
}
