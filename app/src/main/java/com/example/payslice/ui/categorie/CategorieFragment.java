package com.example.payslice.ui.categorie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;

public class CategorieFragment extends Fragment {

    private CategorieViewModel viewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_categorie, container, false);

        // Inizializza RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewCategorie);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // Inizializza l'Adapter con il click listener
        CategoriaAdapter adapter = new CategoriaAdapter(categoria -> {
            // Comportamento al click di una categoria
            String messaggio = "Hai cliccato: " + categoria.getNome();
            Toast.makeText(getContext(), messaggio, Toast.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(adapter);

        // Inizializza ViewModel
        viewModel = new ViewModelProvider(this).get(CategorieViewModel.class);

        // Osserva i dati del ViewModel
        viewModel.getCategorie().observe(getViewLifecycleOwner(), categorie -> {
            adapter.setCategorie(categorie);
        });

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button aggiungiSpesaButton = view.findViewById(R.id.button_spesaCategorie);
        Button aggiungiEntrataButton = view.findViewById(R.id.button_entrataCategorie);

        aggiungiSpesaButton.setOnClickListener(v -> viewModel.loadCategorie("spesa"));
        aggiungiEntrataButton.setOnClickListener(v -> viewModel.loadCategorie("entrata"));
    }
}