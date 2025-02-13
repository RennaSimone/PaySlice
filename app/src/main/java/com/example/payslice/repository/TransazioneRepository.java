package com.example.payslice.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

import com.example.payslice.model.Conto;
import com.example.payslice.model.Transazione;
import com.example.payslice.source.local.TransazioneDataSource;
import com.example.payslice.source.remote.FirebaseTransazioneDataSource;

import java.util.List;

import android.content.Context;
import android.util.Log;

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

    // Inserisce una nuova transazione
    public void insert(Transazione transazione) {
        // Aggiungi la transazione alla base locale
        transazioneDataSource.insert(transazione);
        // Aggiungi la transazione a Firebase sotto l'ID dell'utente
        firebaseDataSource.insert(transazione);
    }

    public LiveData<List<Transazione>> getTransazioniByTipo(String tipo) {
        return transazioneDataSource.getTransazioniByTipo(tipo);
    }

    // Aggiorna una transazione esistente
    public void update(Transazione transazione) {
        // Aggiorna la transazione nella base locale
        transazioneDataSource.update(transazione);
        firebaseDataSource.update(transazione);
    }

    // Elimina una transazione
    public void deleteById(int transazioneId) {
        // Elimina la transazione dalla base locale
        transazioneDataSource.deleteById(transazioneId);

        getTransazioneById(transazioneId).observeForever(new Observer<Transazione>() {
            @Override
            public void onChanged(Transazione transazione) {
                // Una volta che il LiveData emette un valore, puoi eliminare il conto
                if (transazione!= null) {
                    firebaseDataSource.delete(transazione);
                }
            }
        });
    }

    public void eliminaTransazioniByContoId(int contoId) {
        transazioneDataSource.eliminaTransazioniByContoId(contoId);

        transazioneDataSource.getTransazioniByContoId(contoId).observeForever(new Observer<List<Transazione>>() {
            @Override
            public void onChanged(List<Transazione> transazioni) {
                if (transazioni != null && !transazioni.isEmpty()) {
                    Log.d("TransazioneRepository", "Transazioni trovate: " + transazioni.size());

                    for (Transazione transazione : transazioni) {
                        firebaseDataSource.delete(transazione);
                        Log.d("TransazioneRepository", "Eliminata transazione con ID: " + transazione.getId());
                    }
                } else {
                    Log.d("TransazioneRepository", "Nessuna transazione trovata per il conto ID: " + contoId);
                }
            }
        });
    }

    public LiveData<List<Transazione>> getTransazioniByContoId(int contoId) {
        return transazioneDataSource.getTransazioniByContoId(contoId);
    }

    public  LiveData<List<Transazione>> getTransazioniOrderedByData() {
        return transazioneDataSource.getTransazioniOrderedByData();
    }
}
