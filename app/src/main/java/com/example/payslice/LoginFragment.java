package com.example.payslice;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;

import org.apache.commons.validator.routines.EmailValidator;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


public class LoginFragment extends Fragment {


    private TextInputEditText editTextEmail, editTextPassword;
    public LoginFragment() {
        // Required empty public constructor
    }


    public static LoginFragment newInstance() {
        LoginFragment fragment = new LoginFragment();

        return fragment;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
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
                    Intent intent = new Intent(getActivity(), PickACurrency.class);

                    // Bundle bundle = new Bundle();
                    // bundle.putString("EMAIL_KEY", editTextEmail.getText().toString());
                    // intent.putExtra("EMAIL_KEY", editTextEmail.getText().toString());

                    startActivity(intent);
                } else {
                    editTextPassword.setError("The password must have at least 8 characters");
                    Snackbar.make(view.findViewById(android.R.id.content), "Errore password, riprova", Snackbar.LENGTH_SHORT)
                            .show();
                }
            } else {
                editTextEmail.setError("The email must be in correct format");
                Snackbar.make(view.findViewById(android.R.id.content), "Errore email, riprova", Snackbar.LENGTH_SHORT)
                        .show();


            }


            // Log.d(TAG, "Launch new activity");
        });
    }
    private boolean isEmailOk(String email) {
        return EmailValidator.getInstance().isValid(email);
    }

    private boolean isPasswordOk(String password) {
        return password.length() > 7;
    }
}