package com.example.payslice.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;

import com.example.payslice.model.Conto;
import com.example.payslice.source.local.ContoDataSource;
import com.example.payslice.source.remote.FirebaseContoDataSource;

import java.util.List;

public class ContoRepository {
    private final ContoDataSource contoDataSource;
    private final FirebaseContoDataSource firebaseContoDataSource;

    public ContoRepository(Context context, String userId) {
        contoDataSource = new ContoDataSource(context);
        firebaseContoDataSource = new FirebaseContoDataSource(userId);
    }

    // Inserisce un nuovo conto (sia in locale che su Firebase)
    public void insert(Conto conto) {
        contoDataSource.insert(conto);
        firebaseContoDataSource.insert(conto);  // Aggiungi su Firebase
    }

    // Aggiorna un conto (sia in locale che su Firebase)
    public void update(Conto conto) {
        contoDataSource.update(conto);
        firebaseContoDataSource.update(conto);  // Aggiorna su Firebase
    }

    // Elimina un conto (sia in locale che su Firebase)
    public void deleteById(int contoId) {
        contoDataSource.deleteById(contoId);
        firebaseContoDataSource.deleteById(contoId);  // Elimina da Firebase
    }

    // Restituisce tutti i conti
    public LiveData<List<Conto>> getAllConti() {
        return contoDataSource.getAllConti();
    }

    // Restituisce un conto per ID
    public LiveData<Conto> getContoById(int contoId) {
        return contoDataSource.getContoById(contoId);
    }

    public void aggiornaSaldoConto(int contoId, double importo, boolean isEntrata) {
        contoDataSource.aggiornaSaldoConto(contoId, importo, isEntrata);
    }
}
