package com.example.payslice.ui.home.dialog;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.payslice.R;
import com.example.payslice.ui.welcome.LoginActivity;
import com.example.payslice.ui.welcome.viewmodel.UserViewModel;

public class ConfermaLogoutDialog extends DialogFragment {

    private UserViewModel userViewModel;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        userViewModel = new ViewModelProvider(requireActivity()).get(UserViewModel.class);

        return inflater.inflate(R.layout.dialog_conferma_logout, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button confirmButton = view.findViewById(R.id.button_confermaLogout);
        confirmButton.setOnClickListener(v -> {
            userViewModel.logOut();

            // Passa a LoginActivity
            Intent intent = new Intent(requireContext(), LoginActivity.class);
            startActivity(intent);
            requireActivity().finish();
        });

        Button cancelButton = view.findViewById(R.id.button_annullaLogout);
        cancelButton.setOnClickListener(v -> {
            // Annulla il logout
            userViewModel.confirmLogout(false);
            dismiss();
        });
    }
}