package com.example.payslice.ui.bottomNavigationViews.categorie;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.payslice.R;
import com.example.payslice.model.Categoria;

import java.util.ArrayList;
import java.util.List;

public class CategorieViewModel extends ViewModel {

    private final MutableLiveData<List<Categoria>> categorie = new MutableLiveData<>();

    public CategorieViewModel() {
        // Inizializza con categorie di spesa come esempio
        loadCategorie("spesa");
    }

    public LiveData<List<Categoria>> getCategorie() {
        return categorie;
    }

    public void loadCategorie(String tipo) {
        List<Categoria> lista = new ArrayList<>();
        if (tipo.equals("spesa")) {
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
        } else if (tipo.equals("entrata")) {
            lista.add(new Categoria("Altro", "entrata", R.drawable.badge_categoria_altro, 0));
            lista.add(new Categoria("Investimenti", "entrata", R.drawable.badge_categoria_investimenti, 0));
            lista.add(new Categoria("Regali", "entrata", R.drawable.badge_categoria_regali, 0));
            lista.add(new Categoria("Stipendio", "entrata", R.drawable.badge_categoria_stipendio, 0));
        }
        categorie.setValue(lista);
    }
}
