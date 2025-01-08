package com.example.payslice.ui.bottomNavigationViews.home;

import android.content.Intent;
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
import com.example.payslice.databinding.FragmentHomeBinding;
import com.example.payslice.ui.bottomNavigationViews.home.profilo.ProfiloActivity;

public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        HomeViewModel homeViewModel =
                new ViewModelProvider(this).get(HomeViewModel.class);

        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        final TextView textView = binding.textHome;
        homeViewModel.getText().observe(getViewLifecycleOwner(), textView::setText);

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button profiloButton = view.findViewById(R.id.button_profilo);
        Button spesaButton = view.findViewById(R.id.button_spesaHome);
        Button entrataButton = view.findViewById(R.id.button_entrataHome);
        Button aggiungiAttivitaButton = view.findViewById(R.id.button_aggiungiAttivita);

        profiloButton.setOnClickListener(v -> {
                Intent intent = new Intent(getContext(), ProfiloActivity.class);
                startActivity(intent);
        });

        spesaButton.setOnClickListener(v -> {
            Toast.makeText(getActivity(), "Bottone cliccato!", Toast.LENGTH_SHORT).show();
        });

        entrataButton.setOnClickListener(v -> {
            Toast.makeText(getActivity(), "Bottone cliccato!", Toast.LENGTH_SHORT).show();
        });

        aggiungiAttivitaButton.setOnClickListener(v -> {
            Toast.makeText(getActivity(), "Bottone cliccato!", Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}