package com.example.payslice.ui.home.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

import com.example.payslice.R;

public class ConfermaCancellazioneTransazioneDialog extends DialogFragment {

    private static final String ARG_TRANSAZIONE_ID = "TRANSAZIONE_ID";

    public static ConfermaCancellazioneTransazioneDialog newInstance(int transazioneId) {
        ConfermaCancellazioneTransazioneDialog dialog = new ConfermaCancellazioneTransazioneDialog();
        Bundle args = new Bundle();
        args.putInt(ARG_TRANSAZIONE_ID, transazioneId);
        dialog.setArguments(args);
        return dialog;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.dialog_elimina_transazione, container, false);

        int transazioneId = getArguments() != null ? getArguments().getInt(ARG_TRANSAZIONE_ID, -1) : -1;

        Button confirmButton = rootView.findViewById(R.id.buttonDialogConfirm);
        confirmButton.setOnClickListener(v -> {
            if (transazioneId != -1 && getActivity() instanceof OnConfermaCancellazioneListener) {
                // Chiama il metodo dell'interfaccia implementato dall'Activity
                ((OnConfermaCancellazioneListener) getActivity()).onConfermaCancellazione(transazioneId);
            }
            dismiss();
        });

        Button cancelButton = rootView.findViewById(R.id.buttonDialogCancel);
        cancelButton.setOnClickListener(v -> {
            dismiss();
        });

        return rootView;
    }

    // Interfaccia per comunicare con l'Activity
    public interface OnConfermaCancellazioneListener {
        void onConfermaCancellazione(int transazioneId);
    }
}