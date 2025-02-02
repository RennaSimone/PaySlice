package com.example.payslice.source;

import android.content.Context;
import androidx.lifecycle.LiveData;

import com.example.payslice.database.conto.ContoDao;
import com.example.payslice.database.PaySliceDatabase;
import com.example.payslice.model.Conto;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ContoDataSource {

    private final ContoDao contoDao;
    private final ExecutorService executor;

    public ContoDataSource(Context context) {
        PaySliceDatabase database = PaySliceDatabase.getInstance(context);
        contoDao = database.contoDao();
        executor = Executors.newFixedThreadPool(2); // Esecuzione in thread separato
    }

    // Restituisce tutti i conti
    public LiveData<List<Conto>> getAllConti() {
        return contoDao.getAllConti();
    }

    // Inserisce un nuovo conto
    public void insert(Conto conto) {
        executor.execute(() -> contoDao.insert(conto));
    }

    // Aggiorna un conto
    public void update(Conto conto) {
        executor.execute(() -> contoDao.update(conto));
    }

    // Elimina un conto
    public void deleteById(int contoId) {
        executor.execute(() -> contoDao.deleteById(contoId));
    }

    // Restituisce un conto specifico tramite ID
    public LiveData<Conto> getContoById(int contoId) {
        return contoDao.getContoById(contoId);
    }

    public void aggiornaSaldoConto(int contoId, double importo, boolean isEntrata) {
        PaySliceDatabase.databaseWriteExecutor.execute(() -> {
            if (isEntrata) {
                contoDao.aggiungiImportoAlConto(contoId, importo);
            } else {
                contoDao.sottraiImportoDalConto(contoId, importo);
            }
        });
    }
}

