package com.example.payslice.ui.home;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.R;


public class ConfermaLogoutDialog extends DialogFragment {

    private ProfiloViewModel viewModel;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        viewModel = new ViewModelProvider(requireActivity()).get(ProfiloViewModel.class);


        View rootView = inflater.inflate(R.layout.fragment_conferma_logout, container, false);

        Button confirmButton = rootView.findViewById(R.id.button_confermaLogout);
        confirmButton.setOnClickListener(v -> {
            // Conferma il logout
            viewModel.confirmLogout(true);
            dismiss(); // Chiude il dialogo
        });

        Button cancelButton = rootView.findViewById(R.id.button_annullaLogout);
        cancelButton.setOnClickListener(v -> {
            // Annulla il logout
            viewModel.confirmLogout(false);
            dismiss(); // Chiude il dialogo
        });

        return rootView;
    }
}