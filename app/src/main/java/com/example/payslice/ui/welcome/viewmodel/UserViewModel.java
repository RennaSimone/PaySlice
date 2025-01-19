package com.example.payslice.ui.welcome.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.LiveData;

import com.example.payslice.model.Result;
import com.example.payslice.repository.user.UserRepository;
import com.example.payslice.source.user.UserAuthenticationFirebaseDataSource;
import com.example.payslice.model.User;
import com.google.firebase.auth.FirebaseAuth;

// Coordina i dati tra il Repository e la UI.

public class UserViewModel extends ViewModel {

    private final UserRepository userRepository;

    private final MutableLiveData<String> statusMessage = new MutableLiveData<>();
    private final MutableLiveData<Boolean> isAuthenticated = new MutableLiveData<>(false);

    private final MutableLiveData<User> userLiveData = new MutableLiveData<>();
    private final MutableLiveData<String> errorLiveData = new MutableLiveData<>();

    private final MutableLiveData<Boolean> isLoggedOutLiveData = new MutableLiveData<>();

    public UserViewModel() {
        UserAuthenticationFirebaseDataSource userDataSource = new UserAuthenticationFirebaseDataSource();
        this.userRepository = new UserRepository(userDataSource);
    }

    public LiveData<String> getStatusMessage() {
        return statusMessage;
    }

    public MutableLiveData<Boolean> getIsAuthenticated() {
        return isAuthenticated;
    }

    public void register(String email, String password) {
        userRepository.register(email, password).observeForever(result -> {
            if (result instanceof Result.Success) {
                statusMessage.setValue(((Result.Success<String>) result).getData());
                isAuthenticated.setValue(true);
            } else if (result instanceof Result.Error) {
                statusMessage.setValue(((Result.Error<String>) result).getException().getMessage());
            }
        });
    }

    public void login(String email, String password) {
        userRepository.login(email, password).observeForever(result -> {
            if (result instanceof Result.Success) {
                statusMessage.setValue(((Result.Success<String>) result).getData());
                isAuthenticated.setValue(true);
            } else if (result instanceof Result.Error) {
                statusMessage.setValue(((Result.Error<String>) result).getException().getMessage());
            }
        });
    }

    public LiveData<User> getUserLiveData() {
        return userLiveData;
    }

    public LiveData<String> getErrorLiveData() {
        return errorLiveData;
    }

    public void authenticateWithGoogle(String idToken) {
        userRepository.loginWithGoogle(idToken, result -> {
            if (result instanceof Result.Success) {
                User user = ((Result.Success<User>) result).getData();
                userLiveData.postValue(user);
            } else if (result instanceof Result.Error) {
                Exception exception = ((Result.Error<User>) result).getException();
                errorLiveData.postValue(exception.getMessage());
            }
        });
    }
    public void logOut() {
        userRepository.logOut();  // Delegazione del logout al repository
        isLoggedOutLiveData.postValue(true);   // Notifica il successo del logout
    }

    // LiveData per tracciare la conferma dell'utente
    private final MutableLiveData<Boolean> isLogoutConfirmed = new MutableLiveData<>();

    // Getter per LiveData
    public LiveData<Boolean> getLogoutConfirmed() {
        return isLogoutConfirmed;
    }

    // Metodo per impostare lo stato di conferma
    public void confirmLogout(boolean confirmed) {
        isLogoutConfirmed.setValue(confirmed);
    }

    public boolean isUserLoggedIn() {
        return userRepository.isUserLoggedIn();
    }
}
