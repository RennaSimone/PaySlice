package com.example.payslice.repository.conto;

import android.content.Context;
import androidx.lifecycle.LiveData;

import com.example.payslice.model.Conto;
import com.example.payslice.source.ContoDataSource;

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

    public void aggiornaSaldoConto(int contoId, double importo, boolean isEntrata) {
        contoDataSource.aggiornaSaldoConto(contoId, importo, isEntrata);
    }
}
