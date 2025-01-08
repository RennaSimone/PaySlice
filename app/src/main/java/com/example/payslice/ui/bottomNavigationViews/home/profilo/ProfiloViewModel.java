package com.example.payslice.ui.bottomNavigationViews.home.profilo;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ProfiloViewModel extends ViewModel {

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
}