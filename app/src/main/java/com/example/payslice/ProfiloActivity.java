package com.example.payslice;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.payslice.ui.home.HomeFragment;
import com.google.android.material.snackbar.Snackbar;

public class ProfiloActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profilo);

        Button indietroButton = findViewById(R.id.button_indietro);

        indietroButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeFragment.class);
            startActivity(intent);
        });
    }
}