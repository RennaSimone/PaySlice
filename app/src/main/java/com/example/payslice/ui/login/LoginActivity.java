package com.example.payslice.ui.login;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.payslice.R;

public class LoginActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        if (savedInstanceState == null) {
            // Carica il primo Fragment al primo avvio
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, new LoginFragment())
                    .commit();
        }
    }

    public void navigateToCompletionFragment() {
        // Naviga al secondo Fragment
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, new PickACurrencyFragment())
                .addToBackStack(null) // Aggiungi al back stack per poter tornare indietro
                .commit();
    }
}