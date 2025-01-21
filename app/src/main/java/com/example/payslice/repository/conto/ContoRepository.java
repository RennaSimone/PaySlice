package com.example.payslice.repository.conto;

import android.content.Context;
import androidx.lifecycle.LiveData;

import com.example.payslice.model.Conto;
import com.example.payslice.source.conto.ContoDataSource;

import java.util.List;

public class ContoRepository {

    private final ContoDataSource contoDataSource;

    public ContoRepository(Context context) {
        contoDataSource = new ContoDataSource(context);
    }

    // Restituisce tutti i conti
    public LiveData<List<Conto>> getAllConti() {
        return contoDataSource.getAllConti();
    }

    // Inserisce un nuovo conto
    public void insert(Conto conto) {
        contoDataSource.insert(conto);
    }

    // Aggiorna un conto
    public void update(Conto conto) {
        contoDataSource.update(conto);
    }

    // Elimina un conto
    public void deleteById(int contoId) {
        contoDataSource.deleteById(contoId);
    }

    // Restituisce un conto per ID
    public LiveData<Conto> getContoById(int contoId) {
        return contoDataSource.getContoById(contoId);
    }

    // Metodo per inizializzare un conto predefinito
    private void inizializzaContoPredefinito() {
        LiveData<List<Conto>> contiLiveData = contoDataSource.getAllConti();
        contiLiveData.observeForever(conti -> {
            if (conti == null || conti.isEmpty()) {
                Conto contoPredefinito = new Conto("Conto Predefinito", 0.0, true);
                contoDataSource.insert(contoPredefinito);
            }
        });
    }
}
