package com.example.payslice.ui.home.dialog;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.payslice.R;
import com.example.payslice.ui.home.activity.GestisciContoActivity;

public class MancanzaContoDialog extends DialogFragment {

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.dialog_mancanza_conto, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button yesButton = view.findViewById(R.id.btnDialogSi);
        yesButton.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), GestisciContoActivity.class);
            intent.putExtra("FROM_MANCANZA_CONTO_DIALOG", true);
            startActivity(intent);
            dismiss();
        });

        Button noButton = view.findViewById(R.id.btnDialogNo);
        noButton.setOnClickListener(v -> {
            dismiss();
        });
    }
}
