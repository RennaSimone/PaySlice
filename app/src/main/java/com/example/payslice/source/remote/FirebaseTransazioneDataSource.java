package com.example.payslice.source.remote;

import com.example.payslice.model.Transazione;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class FirebaseTransazioneDataSource {

    private final DatabaseReference transazioneRef;

    // Costruttore che riceve l'ID dell'utente per accedere alle transazioni specifiche di quell'utente
    public FirebaseTransazioneDataSource(String userId) {
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://payslice-ccff2-default-rtdb.europe-west1.firebasedatabase.app/");
        transazioneRef = database.getReference("users").child(userId).child("transazioni");
    }

    // Aggiungi una nuova transazione
    public void insert(Transazione transazione) {
        //String transazioneIdString = String.valueOf(transazione.getId()); // Converte l'ID della transazione in Stringa
        //transazioneRef.child(transazioneIdString).setValue(transazione); // Aggiungi la transazione come nodo figlio dell'utente
    }

    // Aggiorna una transazione esistente
    public void update(Transazione transazione) {
        //String transazioneIdString = String.valueOf(transazione.getId()); // Converte l'ID in stringa
        //transazioneRef.child(transazioneIdString).setValue(transazione);
    }

    // Elimina una transazione
    public void deleteById(int transazioneId) {

    }
}


