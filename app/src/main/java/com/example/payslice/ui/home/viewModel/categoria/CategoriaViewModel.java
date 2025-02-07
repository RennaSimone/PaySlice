package com.example.payslice.ui.home.viewModel.categoria;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.payslice.model.Categoria;
import com.example.payslice.repository.CategoriaRepository;

import java.util.List;

public class CategoriaViewModel extends ViewModel {

    private final CategoriaRepository categoriaRepository;
    private final MutableLiveData<List<Categoria>> categorieFiltrate = new MutableLiveData<>();

    public CategoriaViewModel(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public LiveData<List<Categoria>> getCategorie() {
        return categorieFiltrate;  // Ora restituisce le categorie filtrate
    }

    public void getCategorieByTipo(String tipo) {
        categoriaRepository.getCategorieByTipo(tipo).observeForever(categorieFiltrate::postValue);
    }

    public LiveData<Categoria> getCategoriaById(int categoriaId) {
        return categoriaRepository.getCategoriaById(categoriaId);
    }

    public void aggiornaImportoCategoria(int categoriaId, double nuovoImporto) {
        categoriaRepository.aggiornaImportoCategoria(categoriaId, nuovoImporto);
    }

    public String getTipoById(int categoriaId) {
        return categoriaRepository.getTipoById(categoriaId);
    }
}
