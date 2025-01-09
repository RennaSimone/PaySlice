package com.example.payslice;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_login);

        // Riferimenti agli elementi del layout
        Spinner currencySpinner = findViewById(R.id.spinner_currency);
        TextView selectedCurrencyTextView = findViewById(R.id.textView_selected_currency);

        // Listener per la selezione della valuta
        currencySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedCurrency = parent.getItemAtPosition(position).toString();
                selectedCurrencyTextView.setText("Valuta selezionata: " + selectedCurrency);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                // Nessuna azione
            }


        });
    }
}