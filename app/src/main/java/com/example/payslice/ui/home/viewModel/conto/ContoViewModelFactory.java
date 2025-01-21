package com.example.payslice.ui.home.viewModel.conto;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.repository.conto.ContoRepository;

// Questa classe permette di costruire il ViewModel con i parametri personalizzati.
public class ContoViewModelFactory implements ViewModelProvider.Factory {

    private final ContoRepository contoRepository;

    public ContoViewModelFactory(ContoRepository contoRepository) {
        this.contoRepository = contoRepository;
    }

    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {
        if (modelClass.isAssignableFrom(ContoViewModel.class)) {
            return (T) new ContoViewModel(contoRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}