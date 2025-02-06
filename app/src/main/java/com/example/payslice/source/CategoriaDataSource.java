package com.example.payslice.source;

import android.content.Context;
import android.util.Log;

import androidx.lifecycle.LiveData;

import com.example.payslice.R;
import com.example.payslice.database.categoria.CategoriaDao;
import com.example.payslice.database.PaySliceDatabase;
import com.example.payslice.model.Categoria;

import java.util.ArrayList;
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

    // Inserisce un elenco di categorie (solo se necessario)
    public void insertAll(List<Categoria> categorie) {
        executor.execute(() -> categoriaDao.insertAll(categorie));
    }

    public LiveData<List<Categoria>> getCategorieByTipo(String tipo) {
        return categoriaDao.getCategorieByTipo(tipo);
    }

    public LiveData<Categoria> getCategoriaById(int categoriaId) {
        return categoriaDao.getCategoriaById(categoriaId);  // Recupera la categoria tramite l'ID
    }

    // Metodo per ottenere le categorie predefinite
    public static List<Categoria> getCategoriePredefinite() {
        List<Categoria> lista = new ArrayList<>();

        // Categorie di spesa
        lista.add(new Categoria("Altro", "spesa", R.drawable.badge_categoria_altro, 0));
        lista.add(new Categoria("Abbigliamento", "spesa", R.drawable.badge_categoria_abbigliamento, 0));
        lista.add(new Categoria("Benzina", "spesa", R.drawable.badge_categoria_benzina, 0));
        lista.add(new Categoria("Casa", "spesa", R.drawable.badge_categoria_casa, 0));
        lista.add(new Categoria("Cibo", "spesa", R.drawable.badge_categoria_pizza, 0));
        lista.add(new Categoria("Istruzione", "spesa", R.drawable.badge_categoria_istruzione, 0));
        lista.add(new Categoria("Regali", "spesa", R.drawable.badge_categoria_regali, 0));
        lista.add(new Categoria("Ristorante", "spesa", R.drawable.badge_categoria_ristorante, 0));
        lista.add(new Categoria("Salute", "spesa", R.drawable.badge_categoria_salute, 0));
        lista.add(new Categoria("Sport", "spesa", R.drawable.badge_categoria_sport, 0));
        lista.add(new Categoria("Trasporti", "spesa", R.drawable.badge_categoria_trasporti, 0));
        lista.add(new Categoria("Vacanze", "spesa", R.drawable.badge_categoria_vacanze, 0));
        // Categorie di entrata
        lista.add(new Categoria("Altro", "entrata", R.drawable.badge_categoria_altro, 0));
        lista.add(new Categoria("Investimenti", "entrata", R.drawable.badge_categoria_investimenti, 0));
        lista.add(new Categoria("Regali", "entrata", R.drawable.badge_categoria_regali, 0));
        lista.add(new Categoria("Stipendio", "entrata", R.drawable.badge_categoria_stipendio, 0));
        return lista;
    }

    // Metodo per ottenere il nome della categoria in base all'ID
    public String getCategoriaNomeById(int categoriaId) {
        return categoriaDao.getCategoriaNomeById(categoriaId);
    }
/*
    public void aggiornaImportoCategoria(int categoriaId, double nuovoImporto) {
        executor.execute(() -> {
            categoriaDao.updateImportoCategoria(categoriaId, nuovoImporto); // Esegui l'aggiornamento su un thread separato
        });
    }

 */
}

