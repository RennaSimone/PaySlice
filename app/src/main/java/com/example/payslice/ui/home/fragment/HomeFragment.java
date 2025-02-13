package com.example.payslice.ui.home.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.adapter.TransazioneAdapter;
import com.example.payslice.model.User;
import com.example.payslice.repository.CategoriaRepository;
import com.example.payslice.repository.ContoRepository;
import com.example.payslice.repository.TransazioneRepository;
import com.example.payslice.ui.home.activity.GestisciTransazioneActivity;
import com.example.payslice.ui.home.activity.PickACurrencyActivity;
import com.example.payslice.ui.home.dialog.ConfermaLogoutDialog;
import com.example.payslice.ui.home.dialog.MancanzaContoDialog;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModel;
import com.example.payslice.ui.home.viewModel.categoria.CategoriaViewModelFactory;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModel;
import com.example.payslice.ui.home.viewModel.conto.ContoViewModelFactory;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModel;
import com.example.payslice.ui.home.viewModel.transazione.TransazioneViewModelFactory;
import com.example.payslice.ui.welcome.viewmodel.UserViewModel;

import java.util.Locale;

public class HomeFragment extends Fragment {

    private TransazioneViewModel transazioneViewModel;
    private ContoViewModel contoViewModel;

    private boolean canNavigate = false;

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        UserViewModel userViewModel = new ViewModelProvider(requireActivity()).get(UserViewModel.class);
        User user = userViewModel.getLoggedUser();

        // Inizializza il ViewModel e Repository
        TransazioneRepository transazioneRepository = new TransazioneRepository(getContext(), user.getIdToken());
        TransazioneViewModelFactory factory = new TransazioneViewModelFactory(transazioneRepository);
        transazioneViewModel = new ViewModelProvider(this, factory).get(TransazioneViewModel.class);

        ContoRepository contoRepository = new ContoRepository(requireContext(), user.getIdToken());
        ContoViewModelFactory contoFactory = new ContoViewModelFactory(contoRepository);
        contoViewModel = new ViewModelProvider(this, contoFactory).get(ContoViewModel.class);

        // Imposta RecyclerView
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView_transazioni_home);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        TextView totaleTextView = view.findViewById(R.id.totaleValore_in_home);

        contoViewModel.getConti().observe(getViewLifecycleOwner(), conti -> {
            double totale = contoViewModel.getTotaleConsiderato();
            String totaleFormatted = String.format(Locale.getDefault(), "€ %.2f", totale);
            totaleTextView.setText(totaleFormatted);
        });

        TransazioneAdapter adapter = new TransazioneAdapter();
        recyclerView.setAdapter(adapter);
        transazioneViewModel.getTransazioniOrderedByData().observe(getViewLifecycleOwner(), adapter::setTransazioni);

        adapter.setOnTransazioneClickListener(transazione -> {
            Intent intent = new Intent(getContext(), GestisciTransazioneActivity.class);
            intent.putExtra("TRANSAZIONE_ID", transazione.getId()); // Passa l'ID della transazione
            startActivity(intent);
        });

        Button aggiungiTransazioneButton = view.findViewById(R.id.button_aggiungiTransazione);

        aggiungiTransazioneButton.setOnClickListener(v -> {
            contoViewModel.getConti().observe(getViewLifecycleOwner(), conti -> {
                if (conti != null && !conti.isEmpty()) {
                    canNavigate = true;  // I conti sono presenti, possiamo navigare
                } else {
                    showMancanzaContoDialog();
                }
            });

            // Esegui la navigazione solo quando il flag è impostato su true
            if (canNavigate) {
                Intent intent = new Intent(getContext(), GestisciTransazioneActivity.class);
                startActivity(intent);
            }
        });

        ImageView profiloButton = view.findViewById(R.id.button_profilo);

        profiloButton.setOnClickListener(v -> {
            showLogoutConfirmationDialog();
        });

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView exchangeButton = view.findViewById(R.id.button_exchange);

        exchangeButton.setOnClickListener(v -> {
            Log.d("HomeFragment", "Navigazione a PickACurrencyActivity...");
            Intent intent = new Intent(getContext(), PickACurrencyActivity.class);
            startActivity(intent);
        });
    }

    // Metodo spostato fuori da onViewCreated
    private void showLogoutConfirmationDialog() {
        FragmentTransaction transaction = getChildFragmentManager().beginTransaction();
        ConfermaLogoutDialog dialog = new ConfermaLogoutDialog();
        dialog.show(transaction, "logout_confirmation");
    }

    private void showMancanzaContoDialog() {
        MancanzaContoDialog mancataContoDialog = new MancanzaContoDialog();
        mancataContoDialog.show(getChildFragmentManager(), "MancanzaContoDialog");
    }
}
