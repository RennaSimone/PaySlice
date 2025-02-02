package com.example.payslice.repository.conto;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.payslice.model.Categoria;
import com.example.payslice.source.CategoriaDataSource;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class CategoriaRepository {

    private final CategoriaDataSource categoriaDataSource;

    public CategoriaRepository(Context context) {
        categoriaDataSource = new CategoriaDataSource(context);
        this.inizializzaCategoriePredefinite();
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
/*
    // Metodo che aggiorna l'importo della categoria
    public void aggiornaImportoCategoria(int categoriaId, double nuovoImporto) {
            categoriaDataSource.aggiornaImportoCategoria(categoriaId, nuovoImporto); // Esegui l'aggiornamento su un thread separato
    }

 */
}