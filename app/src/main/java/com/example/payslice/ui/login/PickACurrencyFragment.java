package com.example.payslice.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Spinner;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.payslice.R;
import com.example.payslice.ui.bottomNavigationViews.BottomNavigationViewsActivity;

public class PickACurrencyFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_pick_a_currency, container, false);

        // Trova il Spinner
        Spinner spinner = view.findViewById(R.id.spinner_currency);

        Button button = view.findViewById(R.id.button_confirm_currency);

        button.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), BottomNavigationViewsActivity.class);
            startActivity(intent);
        });

        return view;
    }
}