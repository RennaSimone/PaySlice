package com.example.payslice.source.local;

import android.content.Context;

import androidx.lifecycle.LiveData;

import com.example.payslice.database.CategoriaDao;
import com.example.payslice.database.PaySliceDatabase;
import com.example.payslice.model.Categoria;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CategoriaDataSource {

    private final CategoriaDao categoriaDao;
    private final ExecutorService executor;

    public CategoriaDataSource(Context context) {
        PaySliceDatabase database = PaySliceDatabase.getInstance(context);
        categoriaDao = database.categoriaDao();
        executor = Executors.newFixedThreadPool(2); // Esecuzione in thread separato
    }

    // Restituisce tutte le categorie
    public LiveData<List<Categoria>> getAllCategorie() {
        return categoriaDao.getAllCategorie();
    }

    public LiveData<List<Categoria>> getCategorieByTipo(String tipo) {
        return categoriaDao.getCategorieByTipo(tipo);
    }

    public LiveData<Categoria> getCategoriaById(int categoriaId) {
        return categoriaDao.getCategoriaById(categoriaId);  // Recupera la categoria tramite l'ID
    }

    public void aggiornaImportoCategoria(int categoriaId, double nuovoImporto) {
        executor.execute(() -> categoriaDao.aggiornaImportoCategoria(categoriaId, nuovoImporto));
    }

    public String getTipoById(int categoriaId) {
        return categoriaDao.getTipoById(categoriaId);
    }
}

