package com.example.payslice.ui.home.profilo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.R;
import com.example.payslice.ui.welcome.viewmodel.UserViewModel;


public class ConfermaLogoutDialog extends DialogFragment {

    private UserViewModel userViewModel;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        userViewModel = new ViewModelProvider(requireActivity()).get(UserViewModel.class);


        View rootView = inflater.inflate(R.layout.fragment_conferma_logout, container, false);

        Button confirmButton = rootView.findViewById(R.id.button_confermaLogout);
        confirmButton.setOnClickListener(v -> {
            // Conferma il logout
            userViewModel.confirmLogout(true);
            dismiss(); // Chiude il dialogo
        });

        Button cancelButton = rootView.findViewById(R.id.button_annullaLogout);
        cancelButton.setOnClickListener(v -> {
            // Annulla il logout
            userViewModel.confirmLogout(false);
            dismiss(); // Chiude il dialogo
        });

        return rootView;
    }
}