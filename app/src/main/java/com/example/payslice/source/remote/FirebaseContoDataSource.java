package com.example.payslice.source.remote;

import com.example.payslice.model.Conto;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseContoDataSource {
    private DatabaseReference databaseReference;

    public FirebaseContoDataSource(String userId) {
        FirebaseDatabase database = FirebaseDatabase.getInstance("https://payslice-ccff2-default-rtdb.europe-west1.firebasedatabase.app/");
        databaseReference = database.getReference("users").child(userId).child("conti"); // Conti organizzati per userId
    }

    // Inserisce un nuovo conto su Firebase (l'ID è trattato come Stringa per Firebase)
    public void insert(Conto conto) {
        String contoId = String.valueOf(conto.getId());  // Convertiamo l'ID int in Stringa
        databaseReference.child(contoId).setValue(conto);  // Aggiungi il conto su Firebase
    }

    // Aggiorna un conto esistente su Firebase
    public void update(Conto conto) {
        String contoId = String.valueOf(conto.getId());  // Convertiamo l'ID int in Stringa
        databaseReference.child(contoId).setValue(conto);  // Aggiorna il conto su Firebase
    }

    // Elimina un conto per ID su Firebase
    public void deleteById(int contoId) {
        databaseReference.child(String.valueOf(contoId)).removeValue();  // Convertiamo l'ID int in Stringa
    }

    // Ottieni un conto per ID
    public DatabaseReference getContoById(int contoId) {
        return databaseReference.child(String.valueOf(contoId));  // Convertiamo l'ID int in Stringa
    }

    // Ottieni tutti i conti
    public DatabaseReference getAllConti() {
        return databaseReference;  // Ottieni tutti i conti
    }
}

