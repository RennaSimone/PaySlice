package com.example.payslice.source.user;

import android.util.Log;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.payslice.model.Result;
import com.example.payslice.model.User;
import com.example.payslice.repository.user.Callback;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.GoogleAuthProvider;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

// Classe che si occupa delle interazioni con Firebase Authentication

public class UserAuthenticationFirebaseDataSource {

    private final FirebaseAuth firebaseAuth;

    public UserAuthenticationFirebaseDataSource() {
        this.firebaseAuth = FirebaseAuth.getInstance();
    }

    // Registrazione utente
    public LiveData<Result<String>> registerUser(String email, String password) {
        MutableLiveData<Result<String>> resultLiveData = new MutableLiveData<>();

        firebaseAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {

                        FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
                        if (firebaseUser != null) {

                            User user = new User(
                                    firebaseUser.getDisplayName() != null ? firebaseUser.getDisplayName() : "Anonimo",
                                    firebaseUser.getEmail(),
                                    null // L'idToken non è necessario qui
                            );

                            // Salva l'utente nel Realtime Database
                            DatabaseReference databaseReference = FirebaseDatabase.getInstance("https://payslice-ccff2-default-rtdb.europe-west1.firebasedatabase.app/").getReference("users");

                            databaseReference.child(firebaseUser.getUid()).setValue(user)
                                    .addOnCompleteListener(dbTask -> {
                                        if (dbTask.isSuccessful()) {
                                            resultLiveData.setValue(new Result.Success<>("Registrazione e salvataggio completati!"));
                                        } else {
                                            resultLiveData.setValue(new Result.Error<>(dbTask.getException()));
                                        }
                                    });
                        }
                    } else {
                        resultLiveData.setValue(new Result.Error<>(task.getException()));
                    }
                });


        return resultLiveData;
    }


    // Login utente
    public LiveData<Result<String>> loginUser(String email, String password) {
        MutableLiveData<Result<String>> resultLiveData = new MutableLiveData<>();

        firebaseAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        resultLiveData.setValue(new Result.Success<>("Login avvenuto con successo!"));
                    } else {
                        if (task.getException() instanceof FirebaseAuthInvalidUserException) {
                            resultLiveData.setValue(new Result.Error<>(new Exception("Nessun account esistente con questa email")));
                        } else if (task.getException() instanceof FirebaseAuthInvalidCredentialsException) {
                            resultLiveData.setValue(new Result.Error<>(new Exception("Email o password invalida.")));
                        } else {
                            resultLiveData.setValue(new Result.Error<>(task.getException()));
                        }
                    }
                });

        return resultLiveData;
    }

    // Login con google
    public void loginWithGoogle(String idToken, Callback<Result<User>> callback) {
        AuthCredential credential = GoogleAuthProvider.getCredential(idToken, null);
        FirebaseAuth.getInstance().signInWithCredential(credential)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        FirebaseUser firebaseUser = FirebaseAuth.getInstance().getCurrentUser();
                        if (firebaseUser != null) {
                            User user = new User(
                                    firebaseUser.getDisplayName(),
                                    firebaseUser.getEmail(),
                                    idToken
                            );

                            DatabaseReference databaseReference = FirebaseDatabase.getInstance("https://payslice-ccff2-default-rtdb.europe-west1.firebasedatabase.app/").getReference("users");

                            // Controlla se l'utente esiste già nel database
                            databaseReference.child(firebaseUser.getUid()).addListenerForSingleValueEvent(new ValueEventListener() {
                                @Override
                                public void onDataChange(@NonNull DataSnapshot snapshot) {
                                    if (!snapshot.exists()) {
                                        // Se l'utente non esiste, lo salviamo nel database
                                        databaseReference.child(firebaseUser.getUid()).setValue(user);
                                    }
                                    callback.onComplete(new Result.Success<>(user));
                                }

                                @Override
                                public void onCancelled(@NonNull DatabaseError error) {
                                    callback.onComplete(new Result.Error<>(error.toException()));
                                }
                            });

                        } else {
                            callback.onComplete(new Result.Error<>(new Exception("FirebaseUser is null")));
                        }
                    } else {
                        callback.onComplete(new Result.Error<>(task.getException()));
                    }
                });
    }


    public void signOut() {
        FirebaseAuth.getInstance().signOut();
    }

    public boolean isUserLoggedIn() {
        return FirebaseAuth.getInstance().getCurrentUser() != null;
    }

    public User getLoggedUser() {
        FirebaseUser firebaseUser = firebaseAuth.getCurrentUser();
        if (firebaseUser == null) {
            return null;
        } else {
            return new User(firebaseUser.getDisplayName(), firebaseUser.getEmail(), firebaseUser.getUid());
        }
    }
}
