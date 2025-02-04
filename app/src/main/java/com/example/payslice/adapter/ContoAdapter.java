package com.example.payslice.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.model.Conto;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ContoAdapter extends RecyclerView.Adapter<ContoAdapter.ContoViewHolder> {

    private List<Conto> conti = new ArrayList<>();
    private OnContoClickListener listener;

    public interface OnContoClickListener {
        void onContoClick(Conto conto);
    }

    public void setOnContoClickListener(OnContoClickListener listener) {
        this.listener = listener;
    }

    public void setConti(List<Conto> conti) {
        this.conti = conti;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ContoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_conto, parent, false);
        return new ContoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ContoViewHolder holder, int position) {
        Conto conto = conti.get(position);
        holder.nomeConto.setText(conto.getNome());
        holder.importoConto.setText(String.format(Locale.getDefault(), "€ %.2f", conto.getImporto()));

        // Gestione click sul singolo conto
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onContoClick(conto);
            }
        });
    }

    @Override
    public int getItemCount() {
        return conti.size();
    }

    static class ContoViewHolder extends RecyclerView.ViewHolder {
        TextView nomeConto,importoConto;

        public ContoViewHolder(@NonNull View itemView) {
            super(itemView);
            nomeConto = itemView.findViewById(R.id.nomeConto);
            importoConto = itemView.findViewById(R.id.importoConto);
        }
    }
}
