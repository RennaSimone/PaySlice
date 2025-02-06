package com.example.payslice.adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.model.Categoria;
import com.example.payslice.model.Transazione;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class TransazioneAdapter extends RecyclerView.Adapter<TransazioneAdapter.TransazioneViewHolder> {

    private List<Transazione> transazioni = new ArrayList<>();
    private OnTransazioneClickListener listener;

    private static final int TIPO_ENTRATA = 0;
    private static final int TIPO_USCITA = 1;

    public interface OnTransazioneClickListener {
        void onTransazioneClick(Transazione transazione);
    }

    public void setOnTransazioneClickListener(OnTransazioneClickListener listener) {
        this.listener = listener;
    }

    public void setTransazioni(List<Transazione> transazioni) {
        this.transazioni = transazioni;
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        // Restituisci un valore che identifica il tipo di transazione
        if ("entrata".equals(transazioni.get(position).getTipo())) {
            return TIPO_ENTRATA;
        } else {
            return TIPO_USCITA;
        }
    }

    @NonNull
    @Override
    public TransazioneViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        if (viewType == TIPO_ENTRATA) {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_transazione_entrata, parent, false);
        } else {
            view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_transazione_spesa, parent, false);
        }
        return new TransazioneViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TransazioneViewHolder holder, int position) {
        Transazione transazione = transazioni.get(position);
        holder.nomeTransazione.setText(transazione.getNome());
        holder.importoTransazione.setText(String.format(Locale.getDefault(), "€ %.2f", transazione.getImporto()));

        // Gestione click sul singolo conto
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTransazioneClick(transazione);
            }
        });

        // Formatta e mostra la data della transazione
        if (transazione.getData() != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            holder.dataTransazione.setText(sdf.format(transazione.getData()));
        } else {
            holder.dataTransazione.setText("Nessuna data");
        }
    }

    @Override
    public int getItemCount() {
        return transazioni != null ? transazioni.size() : 0;
    }

    static class TransazioneViewHolder extends RecyclerView.ViewHolder {
        TextView nomeTransazione,importoTransazione, dataTransazione;


        public TransazioneViewHolder(@NonNull View itemView) {
            super(itemView);
            nomeTransazione = itemView.findViewById(R.id.nomeTransazione);
            importoTransazione = itemView.findViewById(R.id.importoTransazione);
            dataTransazione = itemView.findViewById(R.id.dataTransazione);
        }
    }
}


