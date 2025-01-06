package com.example.payslice.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.model.Categoria;
import com.example.payslice.model.Conto;
import com.example.payslice.ui.bottomNavigationViews.categorie.OnCategoriaClickListener;

import java.util.List;

public class ContoAdapter extends RecyclerView.Adapter<ContoAdapter.ContoViewHolder> {

    private List<Conto> conti;

    public ContoAdapter(List<Conto> conti) {
        this.conti = conti;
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
        holder.importoConto.setText(String.valueOf(conto.getImporto()));

    }

    @Override
    public int getItemCount() {
        return conti.size();
    }

    static class ContoViewHolder extends RecyclerView.ViewHolder {
        ImageView badgeConto;
        TextView nomeConto;
        TextView importoConto;

        public ContoViewHolder(@NonNull View itemView) {
            super(itemView);
            nomeConto = itemView.findViewById(R.id.nomeConto);
            importoConto = itemView.findViewById(R.id.importoConto);
        }
    }
}
