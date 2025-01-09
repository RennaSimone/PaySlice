package com.example.payslice.ui.login;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.example.payslice.R;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import org.apache.commons.validator.routines.EmailValidator;


public class LoginFragment extends Fragment {


    private TextInputEditText editTextEmail, editTextPassword;
    public LoginFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        return inflater.inflate(R.layout.fragment_login, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        editTextEmail = view.findViewById(R.id.textInputEmail);
        editTextPassword = view.findViewById(R.id.textInputPassword);

        Button loginButton = view.findViewById(R.id.loginButton);

        loginButton.setOnClickListener(v -> {
            if (isEmailOk(editTextEmail.getText().toString()))  {
                if(isPasswordOk(editTextPassword.getText().toString())){
                    // Crea una nuova istanza del Fragment di destinazione
                    PickACurrencyFragment pickACurrencyFragment = new PickACurrencyFragment();

                    // Esegui la transazione per sostituire il Fragment
                    FragmentTransaction transaction = requireActivity().getSupportFragmentManager().beginTransaction();
                    transaction.replace(R.id.fragment_container, pickACurrencyFragment); // ID del contenitore nel layout dell'Activity
                    transaction.addToBackStack(null); // Aggiungi al back stack (per supportare il pulsante "Indietro")
                    transaction.commit(); // Conferma la transazione

                } else {
                    editTextPassword.setError("The password must have at least 8 characters");
                    Snackbar.make(view, "Errore password, riprova", Snackbar.LENGTH_SHORT).show();
                }
            } else {
                editTextEmail.setError("The email must be in correct format");
                Snackbar.make(view, "Errore email, riprova", Snackbar.LENGTH_SHORT).show();
            }
        });
    }
    private boolean isEmailOk(String email) {
        return EmailValidator.getInstance().isValid(email);
    }

    private boolean isPasswordOk(String password) {
        return password.length() > 7;
    }
}