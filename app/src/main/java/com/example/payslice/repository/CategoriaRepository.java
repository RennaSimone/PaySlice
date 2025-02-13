package com.example.payslice.repository;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.payslice.model.Categoria;
import com.example.payslice.source.local.CategoriaDataSource;

import java.util.List;

public class CategoriaRepository {

    private final CategoriaDataSource categoriaDataSource;

    public CategoriaRepository(Context context) {
        categoriaDataSource = new CategoriaDataSource(context);
    }

    public LiveData<List<Categoria>> getAllCategorie() {
        return categoriaDataSource.getAllCategorie();
    };


    public LiveData<List<Categoria>> getCategorieByTipo(String tipo) {
        return categoriaDataSource.getCategorieByTipo(tipo);
    }

    public LiveData<Categoria> getCategoriaById(int categoriaId) {
        return categoriaDataSource.getCategoriaById(categoriaId);  // Restituisce la categoria tramite ID
    }

    // Metodo che aggiorna l'importo della categoria
    public void aggiornaImportoCategoria(int categoriaId, double nuovoImporto) {
        categoriaDataSource.aggiornaImportoCategoria(categoriaId, nuovoImporto);
    }

    public String getTipoById(int categoriaId) {
        return categoriaDataSource.getTipoById(categoriaId);
    }
}