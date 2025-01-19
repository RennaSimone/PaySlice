package com.example.payslice.ui.welcome;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.R;
import com.example.payslice.ui.home.HomeActivity;
import com.example.payslice.ui.welcome.viewmodel.UserViewModel;

public class LoginActivity extends AppCompatActivity {

    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        if (userViewModel.isUserLoggedIn()) {
            // Se l'utente è già autenticato, vai alla Home
            Intent intent = new Intent(this, HomeActivity.class);
            startActivity(intent);
            finish();  // Chiudi l'activity di login
        } else {
            // Mostra la schermata di login
            setContentView(R.layout.activity_login);
        }
    }
}