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

import com.example.payslice.R;
import com.example.payslice.repository.conto.ContoRepository;
import com.example.payslice.ui.home.activity.ProfiloActivity;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;

import java.util.Locale;

public class HomeFragment extends Fragment {

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView profiloButton = view.findViewById(R.id.button_profilo);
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


}