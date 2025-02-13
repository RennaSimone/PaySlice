package com.example.payslice.repository;

import androidx.lifecycle.LiveData;

import com.example.payslice.model.Transazione;
import com.example.payslice.source.local.TransazioneDataSource;
import com.example.payslice.source.remote.FirebaseTransazioneDataSource;

import java.util.List;

import android.content.Context;

public class TransazioneRepository {

    private final TransazioneDataSource transazioneDataSource;
    private FirebaseTransazioneDataSource firebaseDataSource;

    public TransazioneRepository(Context context, String userId) {
        transazioneDataSource = new TransazioneDataSource(context);
        this.firebaseDataSource = new FirebaseTransazioneDataSource(userId);
    }

    // Restituisce le transazioni per categoria
    public LiveData<List<Transazione>> getTransazioniByCategoriaId(int categoriaId) {
        return transazioneDataSource.getTransazioniByCategoriaId(categoriaId);
    }

    // Restituisce una singola transazione per ID
    public LiveData<Transazione> getTransazioneById(int transazioneId) {
        return transazioneDataSource.getTransazioneById(transazioneId);
    }

    // Inserisce una transazione
    public void insert(Transazione transazione) {
        transazioneDataSource.insert(transazione);
        firebaseDataSource.aggiungiTransazione(transazione, );
    }

    public LiveData<List<Transazione>> getTransazioniByTipo(String tipo) {
        return transazioneDataSource.getTransazioniByTipo(tipo);
    }

    // Aggiorna una transazione
    public void update(Transazione transazione) {
        transazioneDataSource.update(transazione);
    }

    public void deleteById(int transazioneId) {
        transazioneDataSource.deleteById(transazioneId);
    }

    public void eliminaTransazioniByContoId(int contoId) {
        transazioneDataSource.eliminaTransazioniByContoId(contoId);
    }

    public LiveData<List<Transazione>> getTransazioniByContoId(int contoId) {
        return transazioneDataSource.getTransazioniByContoId(contoId);
    }

    public  LiveData<List<Transazione>> getTransazioniOrderedByData() {
        return transazioneDataSource.getTransazioniOrderedByData();
    }
}
