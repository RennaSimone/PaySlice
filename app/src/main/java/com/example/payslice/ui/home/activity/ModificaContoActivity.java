package com.example.payslice.ui.home.activity;

import android.content.Intent;
import android.os.Bundle;

import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;


import com.example.payslice.R;
import com.example.payslice.ui.home.HomeActivity;
import com.example.payslice.ui.home.fragment.ContiFragment;

public class ModificaContoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modifica_conto);

        Button indietroButton = findViewById(R.id.button_indietro);

        indietroButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            startActivity(intent);
        });
    }
}