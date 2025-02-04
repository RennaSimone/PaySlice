package com.example.payslice.ui.home.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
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
import com.example.payslice.adapter.CategoriaAdapter;
import com.example.payslice.repository.conto.CategoriaRepository;
import com.example.payslice.ui.home.activity.CategoriaSelezionataActivity;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModel;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModelFactory;

public class CategorieFragment extends Fragment {

    private CategoriaViewModel categoriaViewModel;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_categorie, container, false);

        // Crea ViewModel e Repository
        CategoriaRepository categoriaRepository = new CategoriaRepository(getContext());
        CategoriaViewModelFactory factory = new CategoriaViewModelFactory(categoriaRepository);
        categoriaViewModel = new ViewModelProvider(this, factory).get(CategoriaViewModel.class);

        // Imposta RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewCategorie);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        CategoriaAdapter adapter = new CategoriaAdapter(categoria -> {
            Intent intent = new Intent(getContext(), CategoriaSelezionataActivity.class);
            intent.putExtra("CATEGORIA_ID", categoria.getId());
            getContext().startActivity(intent);
        }, false);
        recyclerView.setAdapter(adapter);

        // Carica le categorie di tipo "spesa" di default
        categoriaViewModel.loadCategorie("spesa");

        // Osserva i cambiamenti nelle categorie
        categoriaViewModel.getCategorie().observe(getViewLifecycleOwner(), categorie -> {
            if (categorie != null) {
                Log.d("CategorieFragment", "Categorie caricate: " + categorie.size());
                adapter.setCategorie(categorie);  // Imposta le categorie nel RecyclerView
            }
        });

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button aggiungiSpesaButton = view.findViewById(R.id.button_spesaCategorie);
        Button aggiungiEntrataButton = view.findViewById(R.id.button_entrataCategorie);

        aggiungiSpesaButton.setOnClickListener(v -> categoriaViewModel.loadCategorie("spesa"));
        aggiungiEntrataButton.setOnClickListener(v -> categoriaViewModel.loadCategorie("entrata"));
    }
}



