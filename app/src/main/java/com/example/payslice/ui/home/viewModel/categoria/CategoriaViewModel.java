package com.example.payslice.ui.home.viewModel.categoria;

import android.util.Log;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.payslice.R;
import com.example.payslice.model.Categoria;
import com.example.payslice.repository.conto.CategoriaRepository;

import java.util.List;

public class CategoriaViewModel extends ViewModel {

    private final CategoriaRepository categoriaRepository;
    private final MutableLiveData<List<Categoria>> categorie = new MutableLiveData<>();

    // Nuovo costruttore per passare direttamente il CategoriaRepository
    public CategoriaViewModel(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public LiveData<List<Categoria>> getCategorie() {
        return categorie;
    }

    public void loadCategorie(String tipo) {
        categoriaRepository.getCategorieByTipo(tipo).observeForever(categorie::setValue);
    }

    public LiveData<Categoria> getCategoriaById(int categoriaId) {
        return categoriaRepository.getCategoriaById(categoriaId);  // Restituisce la categoria tramite ID
    }
/*
    // Metodo per aggiornare l'importo della categoria
    public void aggiornaImportoCategoria(int categoriaId, double nuovoImporto) {
        categoriaRepository.aggiornaImportoCategoria(categoriaId, nuovoImporto);
    }
    */
}