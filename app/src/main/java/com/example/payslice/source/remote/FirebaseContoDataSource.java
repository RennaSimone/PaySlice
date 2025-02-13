package com.example.payslice.source.remote;

import android.util.Log;

import com.example.payslice.model.Conto;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class FirebaseContoDataSource {

    private final DatabaseReference contoRef;

    public FirebaseContoDataSource(String userId) {
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://payslice-ccff2-default-rtdb.europe-west1.firebasedatabase.app/");
        contoRef = database.getReference("users").child(userId).child("conti");
    }

    // Aggiungi una nuova transazione
    public void insert(Conto conto) {
        contoRef.push().setValue(conto);
    }

    public void update(Conto conto) {
        contoRef.orderByChild("id").equalTo(conto.getId()).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    // Log per vedere quante voci sono state trovate
                    Log.d("FirebaseContoDataSource", "Conti trovati: " + dataSnapshot.getChildrenCount());

                    for (DataSnapshot childSnapshot : dataSnapshot.getChildren()) {
                        String firebaseKey = childSnapshot.getKey(); // Ottiene la chiave Firebase del conto
                        Log.d("FirebaseContoDataSource", "ID trovato: " + firebaseKey); // Log della chiave trovata
                        contoRef.child(firebaseKey).setValue(conto); // Sovrascrive il conto
                        Log.d("FirebaseContoDataSource", "Conto aggiornato con ID: " + firebaseKey); // Log del conto aggiornato
                        break; // Aggiorna solo il primo trovato (se gli ID sono univoci)
                    }
                } else {
                    Log.d("FirebaseContoDataSource", "Nessun conto trovato con l'ID: " + conto.getId());
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Log.e("FirebaseContoDataSource", "Errore durante l'aggiornamento: " + databaseError.getMessage());
            }
        });
    }

    public void delete(Conto conto) {
        contoRef.orderByChild("id").equalTo(conto.getId()).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                if (dataSnapshot.exists()) {
                    // Log per vedere quante voci sono state trovate
                    Log.d("FirebaseContoDataSource", "Conti trovati: " + dataSnapshot.getChildrenCount());

                    for (DataSnapshot childSnapshot : dataSnapshot.getChildren()) {
                        String firebaseKey = childSnapshot.getKey(); // Ottiene la chiave Firebase del conto
                        Log.d("FirebaseContoDataSource", "ID trovato: " + firebaseKey); // Log della chiave trovata
                        contoRef.child(firebaseKey).removeValue() // Rimuove il conto
                                .addOnSuccessListener(aVoid -> {
                                    Log.d("FirebaseContoDataSource", "Conto eliminato con ID: " + firebaseKey); // Log del conto eliminato
                                })
                                .addOnFailureListener(e -> {
                                    Log.e("FirebaseContoDataSource", "Errore durante l'eliminazione del conto: " + e.getMessage()); // Log dell'errore
                                });
                        break; // Elimina solo il primo trovato (se gli ID sono univoci)
                    }
                } else {
                    Log.d("FirebaseContoDataSource", "Nessun conto trovato con l'ID: " + conto.getId());
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                Log.e("FirebaseContoDataSource", "Errore durante l'eliminazione: " + databaseError.getMessage());
            }
        });
    }


}