package com.example.payslice.ui.home.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.R;
import com.example.payslice.ui.home.fragment.HomeFragment;
import com.example.payslice.ui.home.dialog.ConfermaLogoutDialog;
import com.example.payslice.ui.welcome.LoginActivity;
import com.example.payslice.ui.welcome.viewmodel.UserViewModel;

public class ProfiloActivity extends AppCompatActivity {

    private UserViewModel userViewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profilo);

        Button logoutButton = findViewById(R.id.button_disconnettiProfilo);
        Button indietroButton = findViewById(R.id.button_indietro);

        userViewModel = new ViewModelProvider(this).get(UserViewModel.class);

        logoutButton.setOnClickListener(v -> {
            showLogoutConfirmationDialog();
        });

        userViewModel.getLogoutConfirmed().observe(this, confirmed -> {
            if (confirmed) {
                userViewModel.logOut();
                Intent intent = new Intent(this, LoginActivity.class);
                startActivity(intent);
            }
        });

        indietroButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeFragment.class);
            startActivity(intent);
        });
    }

    private void showLogoutConfirmationDialog() {
        // Crea e mostra il DialogFragment
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        ConfermaLogoutDialog dialog = new ConfermaLogoutDialog();
        dialog.show(transaction, "logout_confirmation");
    }
}