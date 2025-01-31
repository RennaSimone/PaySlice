package com.example.payslice.ui.home.viewModel.categoria;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.repository.conto.CategoriaRepository;

public class CategoriaViewModelFactory implements ViewModelProvider.Factory {

    private final CategoriaRepository categoriaRepository;

    public CategoriaViewModelFactory(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @NonNull
    @Override
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(CategoriaViewModel.class)) {
            // Passa direttamente il CategoriaRepository
            return (T) new CategoriaViewModel(categoriaRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}

