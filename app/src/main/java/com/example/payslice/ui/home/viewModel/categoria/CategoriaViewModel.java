package com.example.payslice.ui.home.viewModel.categoria;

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

    public int getBadgeFromIdCategoria(int idCategoria) {
        String nomeCategoria = categoriaRepository.getCategoriaNomeById(idCategoria);
        switch (nomeCategoria) {
            case "Altro":
                return R.drawable.badge_categoria_altro;
            case "Abbigliamento":
                return R.drawable.badge_categoria_abbigliamento;
            case "Benzina":
                return R.drawable.badge_categoria_benzina;
            case "Casa":
                return R.drawable.badge_categoria_casa;
            case "Cibo":
                return R.drawable.badge_categoria_pizza;
            case "Istruzione":
                return R.drawable.badge_categoria_istruzione;
            case "Regali":
                return R.drawable.badge_categoria_regali;
            case "Ristorante":
                return R.drawable.badge_categoria_ristorante;
            case "Salute":
                return R.drawable.badge_categoria_salute;
            case "Sport":
                return R.drawable.badge_categoria_sport;
            case "Trasporti":
                return R.drawable.badge_categoria_trasporti;
            case "Vacanze":
                return R.drawable.badge_categoria_vacanze;
            case "Investimenti":
                return R.drawable.badge_categoria_investimenti;
            case "Stipendio":
                return R.drawable.badge_categoria_stipendio;
            default:
                return R.drawable.badge_categoria_altro; // Default se non trovata
        }
    }
}