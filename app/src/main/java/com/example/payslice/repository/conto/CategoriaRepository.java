package com.example.payslice.repository.conto;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.payslice.model.Categoria;
import com.example.payslice.source.CategoriaDataSource;

import java.util.List;

public class CategoriaRepository {

    private final CategoriaDataSource categoriaDataSource;

    public CategoriaRepository(Context context) {
        categoriaDataSource = new CategoriaDataSource(context);
        this.inizializzaCategoriePredefinite();
    }

    // Restituisce tutte le categorie
    public LiveData<List<Categoria>> getAllCategorie() {
        return categoriaDataSource.getAllCategorie();
    }

    // Metodo per inizializzare le categorie predefinite
    public void inizializzaCategoriePredefinite() {
        LiveData<List<Categoria>> categorieLiveData = categoriaDataSource.getAllCategorie();
        categorieLiveData.observeForever(categorie -> {
            if (categorie == null || categorie.isEmpty()) {
                // Aggiungi categorie predefinite
                List<Categoria> categoriePredefinite = CategoriaDataSource.getCategoriePredefinite();
                categoriaDataSource.insertAll(categoriePredefinite);
            }
        });
    }
    public LiveData<List<Categoria>> getCategorieByTipo(String tipo) {
        return categoriaDataSource.getCategorieByTipo(tipo);
    }

    public LiveData<Categoria> getCategoriaById(int categoriaId) {
        return categoriaDataSource.getCategoriaById(categoriaId);  // Restituisce la categoria tramite ID
    }

    // Aggiungi il metodo per ottenere il nome della categoria dato un id
    public String getCategoriaNomeById(int idCategoria) {
        return categoriaDataSource.getCategoriaNomeById(idCategoria);
    }
}