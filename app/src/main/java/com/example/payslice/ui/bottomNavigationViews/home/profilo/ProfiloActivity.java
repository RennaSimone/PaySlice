package com.example.payslice.ui.bottomNavigationViews.home.profilo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.R;
import com.example.payslice.ui.bottomNavigationViews.home.HomeFragment;

public class ProfiloActivity extends AppCompatActivity {

    private ProfiloViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profilo);

        Button logoutButton = findViewById(R.id.button_disconnettiProfilo);
        Button indietroButton = findViewById(R.id.button_indietro);

        viewModel = new ViewModelProvider(this).get(ProfiloViewModel.class);

        logoutButton.setOnClickListener(v -> {
            showLogoutConfirmationDialog();
        });

        viewModel.getLogoutConfirmed().observe(this, confirmed -> {
            if (confirmed) {
                //LOGOUT CONFERMATO, AGGIUNGERE DISCONNESSIONE
            } else {
                //Operazione annullata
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