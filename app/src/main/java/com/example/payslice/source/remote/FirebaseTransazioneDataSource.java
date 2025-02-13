package com.example.payslice.source.remote;

import com.example.payslice.model.Transazione;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class FirebaseTransazioneDataSource {

    private DatabaseReference transazioniRef;

    public FirebaseTransazioneDataSource(String userId) {
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://payslice-ccff2-default-rtdb.europe-west1.firebasedatabase.app/");
        transazioniRef = database.getReference("users").child(userId).child("transazioni");
    }

    public void aggiungiTransazione(Transazione transazione) {
        String id = transazioniRef.push().getKey();
        transazioniRef.child(id).setValue(transazione);
    }

    public void eliminaTransazione(String transazioneId) {
        transazioniRef.child(transazioneId).removeValue();
    }

    public void aggiornaTransazione(String transazioneId, Transazione transazione) {
        transazioniRef.child(transazioneId).setValue(transazione);
    }

    public void ascoltaTransazioni(ValueEventListener listener) {
        transazioniRef.addValueEventListener(listener);
    }
}

