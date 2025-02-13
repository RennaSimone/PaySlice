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
import com.example.payslice.model.User;
import com.example.payslice.repository.ContoRepository;
import com.example.payslice.ui.home.activity.ContoSelezionatoActivity;
import com.example.payslice.ui.home.activity.GestisciContoActivity;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;
import com.example.payslice.ui.welcome.viewmodel.UserViewModel;

import java.util.Locale;

public class ContiFragment extends Fragment {

    private ContoViewModel contoViewModel;
    private TextView totaleTextView;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_conti, container, false);
        UserViewModel userViewModel = new ViewModelProvider(this).get(UserViewModel.class);
        User user = userViewModel.getLoggedUser();

        ContoRepository contoRepository = new ContoRepository(getContext(), user.getIdToken());
        ContoViewModelFactory factory = new ContoViewModelFactory(contoRepository);
        contoViewModel = new ViewModelProvider(this, factory).get(ContoViewModel.class);

        // Configurazione della RecyclerView
        RecyclerView recyclerView = root.findViewById(R.id.recyclerViewConti);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        ContoAdapter adapter = new ContoAdapter();
        recyclerView.setAdapter(adapter);

        // Osserva i conti per aggiornare il RecyclerView
        contoViewModel.getConti().observe(getViewLifecycleOwner(), conti -> {
            adapter.setConti(conti);
            // Aggiorna il totale mostrato nella TextView
            aggiornaTotale();
        });

        // Osserva i dati
        contoViewModel.getConti().observe(getViewLifecycleOwner(), adapter::setConti);

        totaleTextView = root.findViewById(R.id.importo_in_conti);

        adapter.setOnContoClickListener(conto -> {
            Intent intent = new Intent(getContext(), ContoSelezionatoActivity.class);
            intent.putExtra("CONTO_ID", conto.getId()); // Passa l'ID del conto
            startActivity(intent);
        });

        return root;
    }

    private void aggiornaTotale() {
        double totale = contoViewModel.getTotaleConsiderato();
        String totaleFormatted = String.format(Locale.getDefault(), "€ %.2f", totale);
        totaleTextView.setText(totaleFormatted); // Mostra solo l'importo
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button aggiungiConto = view.findViewById(R.id.button_aggiungiConto);

        aggiungiConto.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), GestisciContoActivity.class);
            startActivity(intent);
        });
    }
}
