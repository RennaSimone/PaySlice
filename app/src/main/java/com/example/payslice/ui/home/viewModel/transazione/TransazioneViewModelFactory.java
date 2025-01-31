package com.example.payslice.ui.home.viewModel.transazione;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.repository.conto.TransazioneRepository;

public class TransazioneViewModelFactory implements ViewModelProvider.Factory {

    private final TransazioneRepository transazioneRepository;

    // Costruttore per passare il TransazioneRepository
    public TransazioneViewModelFactory(TransazioneRepository transazioneRepository) {
        this.transazioneRepository = transazioneRepository;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        // Restituisce una nuova istanza di TransazioneViewModel
        if (modelClass.isAssignableFrom(TransazioneViewModel.class)) {
            return (T) new TransazioneViewModel(transazioneRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}

