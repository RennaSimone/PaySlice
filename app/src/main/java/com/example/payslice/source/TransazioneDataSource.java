package com.example.payslice.source;

import androidx.lifecycle.LiveData;

import com.example.payslice.database.transazione.TransazioneDao;
import com.example.payslice.database.PaySliceDatabase;
import com.example.payslice.model.Transazione;

import java.util.List;

import android.content.Context;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TransazioneDataSource {

    private final TransazioneDao transazioneDao;
    private final ExecutorService executor;

    public TransazioneDataSource(Context context) {
        PaySliceDatabase database = PaySliceDatabase.getInstance(context);
        transazioneDao = database.transazioneDao();
        executor = Executors.newFixedThreadPool(2); // Esecuzione in thread separato per evitare blocchi
    }

    // Restituisce tutte le transazioni
    public LiveData<List<Transazione>> getAllTransazioni() {
        return transazioneDao.getAllTransazioni();
    }

    // Restituisce le transazioni filtrate per categoria
    public LiveData<List<Transazione>> getTransazioniByCategoriaId(int categoriaId) {
        return transazioneDao.getTransazioniByCategoriaId(categoriaId);
    }

    // Restituisce le transazioni filtrate per conto
    public LiveData<List<Transazione>> getTransazioniByContoId(int contoId) {
        return transazioneDao.getTransazioniByContoId(contoId);
    }

    // Restituisce una transazione tramite ID
    public LiveData<Transazione> getTransazioneById(int id) {
        return transazioneDao.getTransazioneById(id);
    }

    // Inserisce una transazione
    public void insert(Transazione transazione) {
        executor.execute(() -> transazioneDao.insert(transazione));
    }

    // Inserisce tutte le transazioni
    public void insertAll(List<Transazione> transazioni) {
        executor.execute(() -> transazioneDao.insertAll(transazioni));
    }

    // Aggiorna una transazione
    public void update(Transazione transazione) {
        executor.execute(() -> transazioneDao.update(transazione));
    }

    public LiveData<List<Transazione>> getTransazioniByTipo(String tipo) {
        return transazioneDao.getTransazioniByTipo(tipo);
    }

    public void deleteById (int transazioneId) {
        executor.execute(() -> transazioneDao.deleteById(transazioneId));
    }

    public void eliminaTransazioniByContoId(int contoId) {
        executor.execute(() -> transazioneDao.eliminaTransazioniByContoId(contoId));
    }

    public  LiveData<List<Transazione>> getTransazioniOrderedByData() {
        return transazioneDao.getTransazioniOrderedByData();
    }
}