package com.example.payslice.ui.categorie;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.R;
import com.example.payslice.databinding.FragmentCategorieBinding;

public class CategorieFragment extends Fragment {

    private FragmentCategorieBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        CategorieViewModel categorieViewModel =
                new ViewModelProvider(this).get(CategorieViewModel.class);

        binding = FragmentCategorieBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textCategorie;
        categorieViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);
        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button aggiungiSpesaButton = view.findViewById(R.id.button_spesaCategorie);
        Button aggiungiEntrataButton = view.findViewById(R.id.button_entrataCategorie);
        Button aggiungiCategoriaButton = view.findViewById(R.id.button_aggiungiCategoria);

        aggiungiSpesaButton.setOnClickListener(v -> {
            Toast.makeText(getActivity(), "Bottone cliccato!", Toast.LENGTH_SHORT).show();
        });

        aggiungiEntrataButton.setOnClickListener(v -> {
            Toast.makeText(getActivity(), "Bottone cliccato!", Toast.LENGTH_SHORT).show();
        });

        aggiungiCategoriaButton.setOnClickListener(v -> {
            Toast.makeText(getActivity(), "Bottone cliccato!", Toast.LENGTH_SHORT).show();
        });

    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}