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

public class ConfermaCancellazioneContoDialog extends DialogFragment {

    private static final String ARG_CONTO_ID = "CONTO_ID";

    public static ConfermaCancellazioneContoDialog newInstance(int contoId) {
        ConfermaCancellazioneContoDialog dialog = new ConfermaCancellazioneContoDialog();
        Bundle args = new Bundle();
        args.putInt(ARG_CONTO_ID, contoId);
        dialog.setArguments(args);
        return dialog;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        View rootView = inflater.inflate(R.layout.dialog_elimina_conto, container, false);

        int contoId = getArguments() != null ? getArguments().getInt(ARG_CONTO_ID, -1) : -1;

        Button confirmButton = rootView.findViewById(R.id.btnDialogConfirm);
        confirmButton.setOnClickListener(v -> {
            if (contoId != -1 && getActivity() instanceof OnConfermaCancellazioneListener) {
                // Chiama il metodo dell'interfaccia implementato dall'Activity
                ((OnConfermaCancellazioneListener) getActivity()).onConfermaCancellazione(contoId);
            }
            dismiss();
        });

        Button cancelButton = rootView.findViewById(R.id.btnDialogCancel);
        cancelButton.setOnClickListener(v -> {
            dismiss();
        });

        return rootView;
    }

    // Interfaccia per comunicare con l'Activity
    public interface OnConfermaCancellazioneListener {
        void onConfermaCancellazione(int contoId);
    }
}
