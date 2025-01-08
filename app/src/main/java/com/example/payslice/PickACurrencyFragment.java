package com.example.payslice;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.payslice.R;

public class PickACurrencyFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_pick_a_currency, container, false);

        // Trova il Spinner
        Spinner spinner = view.findViewById(R.id.spinner_currency);

        // Puoi aggiungere logica qui per gestire lo Spinner
        // ...

        return view;
    }
}