package com.example.payslice.repository.user;

import androidx.lifecycle.LiveData;

import com.example.payslice.model.Result;
import com.example.payslice.model.User;
import com.example.payslice.source.user.UserAuthenticationFirebaseDataSource;
import com.google.firebase.auth.FirebaseUser;

// Classe che gestisce l'accesso ai dati tramite UserAuthenticationFirebaseDataSource

public class UserRepository {

    private final UserAuthenticationFirebaseDataSource userDataSource;

    public UserRepository(UserAuthenticationFirebaseDataSource userDataSource) {
        this.userDataSource = userDataSource;
    }

    public LiveData<Result<String>> register(String email, String password) {
        return userDataSource.registerUser(email, password);
    }

    public LiveData<Result<String>> login(String email, String password) {
        return userDataSource.loginUser(email, password);
    }

    public void loginWithGoogle(String idToken, Callback<Result<User>> callback) {
        userDataSource.loginWithGoogle(idToken, callback);
    }

    public void logOut() {
        userDataSource.signOut();  // Delegazione del logout al DataSource
    }

    public boolean isUserLoggedIn() {
        return userDataSource.isUserLoggedIn();
    }

    public User getLoggedUser() {
        return userDataSource.getLoggedUser();
    }
}
