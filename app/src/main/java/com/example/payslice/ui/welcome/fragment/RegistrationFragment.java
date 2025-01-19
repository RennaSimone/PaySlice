package com.example.payslice.ui.welcome.fragment;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import com.example.payslice.R;
import com.example.payslice.ui.welcome.viewmodel.UserViewModel;
import com.example.payslice.util.Constants;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import org.apache.commons.validator.routines.EmailValidator;

public class RegistrationFragment extends Fragment {

    private UserViewModel userViewModel;
    private TextInputEditText textInputEmail, textInputPassword;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_registration, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        textInputEmail = view.findViewById(R.id.textInputEmail);
        textInputPassword = view.findViewById(R.id.textInputPassword);

        Button confirmRegistrationButton = view.findViewById(R.id.confirmRegistrationButton);

        userViewModel = new ViewModelProvider(requireActivity()).get(UserViewModel.class);

        TextView statusTextView = view.findViewById(R.id.statusTextView);

        userViewModel.getStatusMessage().observe(getViewLifecycleOwner(), statusMessage -> {
            statusTextView.setText(statusMessage);
            statusTextView.setVisibility(View.VISIBLE);
        });

        confirmRegistrationButton.setOnClickListener(v -> {
            String email = textInputEmail.getText().toString().trim();
            String password = textInputPassword.getText().toString().trim();

            userViewModel.getIsAuthenticated().setValue(false);

            if (isEmailOk(email) & isPasswordOk(password)) {
                userViewModel.register(email, password);
                userViewModel.getIsAuthenticated().observe(getViewLifecycleOwner(), isSuccessful -> {
                    if (isSuccessful != null) {
                        if (isSuccessful) {
                            Navigation.findNavController(view).navigate(
                                    R.id.action_registrationFragment_to_loginFragment);
                        }
                    }
                });
            } else
            if (!isEmailOk(email)) {
                Snackbar.make(requireActivity().findViewById(android.R.id.content),
                        "Email non valida",
                        Snackbar.LENGTH_SHORT).show();
            }
            if (!isPasswordOk(password)) {
                Snackbar.make(requireActivity().findViewById(android.R.id.content),
                        "La password deve avere almeno 8 caratteri",
                        Snackbar.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Checks if the email address has a correct format.
     * @param email The email address to be validated
     * @return true if the email address is valid, false otherwise
     */
    private boolean isEmailOk(String email) {
        // Check if the email is valid through the use of this library:
        // https://commons.apache.org/proper/commons-validator/
        if (!EmailValidator.getInstance().isValid((email))) {
            textInputEmail.setError(getString(R.string.error_email_login));
            return false;
        } else {
            textInputEmail.setError(null);
            return true;
        }
    }

    /**
     * Checks if the password is not empty.
     * @param password The password to be checked
     * @return True if the password has at least 6 characters, false otherwise
     */

    private boolean isPasswordOk(String password) {
        // Check if the password length is correct
        if (password.isEmpty() || password.length() < Constants.MINIMUM_LENGTH_PASSWORD) {
            textInputPassword.setError(getString(R.string.error_password_login));
            return false;
        } else {
            textInputPassword.setError(null);
            return true;
        }
    }
}