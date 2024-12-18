package com.example.payslice;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.card.MaterialCardView;

public class Cat extends AppCompatActivity {

    private MaterialCardView regaliCard;
    private MaterialCardView viaggiCard;
    private MaterialCardView altroCard;
    private MaterialCardView autoCard;
    private MaterialCardView casaCard;
    private MaterialCardView ciboCard;
    private MaterialCardView saluteCard;
    private MaterialCardView serateCard;
    private MaterialCardView shoppingCard;
    private MaterialCardView trasportiCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_cat);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        regaliCard = findViewById(R.id.card_regali);
        viaggiCard = findViewById(R.id.card_viaggi);
        altroCard = findViewById(R.id.card_altro);
        autoCard = findViewById(R.id.card_auto);
        casaCard = findViewById(R.id.card_casa);
        ciboCard = findViewById(R.id.card_cibo);
        regaliCard = findViewById(R.id.card_regali);
        saluteCard = findViewById(R.id.card_salute);
        serateCard = findViewById(R.id.card_serate);
        shoppingCard = findViewById(R.id.card_shopping);
        trasportiCard = findViewById(R.id.card_trasporti);



        regaliCard.setOnClickListener(view -> {
            regaliCard.setChecked(!regaliCard.isChecked());
            viaggiCard.setChecked(false);
            altroCard.setChecked(false);
            autoCard.setChecked(false);
            casaCard.setChecked(false);
            ciboCard.setChecked(false);
            saluteCard.setChecked(false);
            serateCard.setChecked(false);
            shoppingCard.setChecked(false);
            trasportiCard.setChecked(false);

        });

        viaggiCard.setOnClickListener(view -> {
            viaggiCard.setChecked(!viaggiCard.isChecked());
            altroCard.setChecked(false);
            autoCard.setChecked(false);
            casaCard.setChecked(false);
            ciboCard.setChecked(false);
            regaliCard.setChecked(false);
            saluteCard.setChecked(false);
            serateCard.setChecked(false);
            shoppingCard.setChecked(false);
            trasportiCard.setChecked(false);
        });

        altroCard.setOnClickListener(view -> {
            altroCard.setChecked(!altroCard.isChecked());
            viaggiCard.setChecked(false);
            autoCard.setChecked(false);
            casaCard.setChecked(false);
            ciboCard.setChecked(false);
            regaliCard.setChecked(false);
            saluteCard.setChecked(false);
            serateCard.setChecked(false);
            shoppingCard.setChecked(false);
            trasportiCard.setChecked(false);

        });

        autoCard.setOnClickListener(view -> {
            autoCard.setChecked(!autoCard.isChecked());
            viaggiCard.setChecked(false);
            altroCard.setChecked(false);
            casaCard.setChecked(false);
            ciboCard.setChecked(false);
            regaliCard.setChecked(false);
            saluteCard.setChecked(false);
            serateCard.setChecked(false);
            shoppingCard.setChecked(false);
            trasportiCard.setChecked(false);

        });

        casaCard.setOnClickListener(view -> {
            casaCard.setChecked(!casaCard.isChecked());
            viaggiCard.setChecked(false);
            altroCard.setChecked(false);
            autoCard.setChecked(false);
            ciboCard.setChecked(false);
            regaliCard.setChecked(false);
            saluteCard.setChecked(false);
            serateCard.setChecked(false);
            shoppingCard.setChecked(false);
            trasportiCard.setChecked(false);

        });

        ciboCard.setOnClickListener(view -> {
            ciboCard.setChecked(!ciboCard.isChecked());
            viaggiCard.setChecked(false);
            altroCard.setChecked(false);
            autoCard.setChecked(false);
            casaCard.setChecked(false);
            regaliCard.setChecked(false);
            saluteCard.setChecked(false);
            serateCard.setChecked(false);
            shoppingCard.setChecked(false);
            trasportiCard.setChecked(false);

        });

        saluteCard.setOnClickListener(view -> {
            saluteCard.setChecked(!saluteCard.isChecked());
            viaggiCard.setChecked(false);
            altroCard.setChecked(false);
            autoCard.setChecked(false);
            casaCard.setChecked(false);
            ciboCard.setChecked(false);
            regaliCard.setChecked(false);
            serateCard.setChecked(false);
            shoppingCard.setChecked(false);
            trasportiCard.setChecked(false);

        });

        serateCard.setOnClickListener(view -> {
            serateCard.setChecked(!serateCard.isChecked());
            viaggiCard.setChecked(false);
            altroCard.setChecked(false);
            autoCard.setChecked(false);
            casaCard.setChecked(false);
            ciboCard.setChecked(false);
            regaliCard.setChecked(false);
            saluteCard.setChecked(false);
            shoppingCard.setChecked(false);
            trasportiCard.setChecked(false);

        });

        shoppingCard.setOnClickListener(view -> {
            shoppingCard.setChecked(!shoppingCard.isChecked());
            viaggiCard.setChecked(false);
            altroCard.setChecked(false);
            autoCard.setChecked(false);
            casaCard.setChecked(false);
            ciboCard.setChecked(false);
            regaliCard.setChecked(false);
            saluteCard.setChecked(false);
            serateCard.setChecked(false);
            trasportiCard.setChecked(false);

        });

        trasportiCard.setOnClickListener(view -> {
            trasportiCard.setChecked(!trasportiCard.isChecked());
            viaggiCard.setChecked(false);
            altroCard.setChecked(false);
            autoCard.setChecked(false);
            casaCard.setChecked(false);
            ciboCard.setChecked(false);
            regaliCard.setChecked(false);
            saluteCard.setChecked(false);
            serateCard.setChecked(false);
            shoppingCard.setChecked(false);

        });

    }
}