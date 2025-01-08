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
import com.example.payslice.ui.bottomNavigationViews.categorie.OnCategoriaClickListener;

import java.util.List;

public class CategoriaAdapter extends RecyclerView.Adapter<CategoriaAdapter.CategoriaViewHolder> {

    private List<Categoria> categorie;
    private final OnCategoriaClickListener listener;

    public void setCategorie(List<Categoria> categorie) {
        this.categorie = categorie;
        notifyDataSetChanged();
    }

    public CategoriaAdapter(OnCategoriaClickListener listener) {
        this.listener = listener;
    }

    @NonNull
    @Override
    public CategoriaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.card_categoria, parent, false);
        return new CategoriaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoriaViewHolder holder, int position) {
        Categoria categoria = categorie.get(position);
        holder.bind(categoria, listener);
    }

    @Override
    public int getItemCount() {
        return categorie != null ? categorie.size() : 0;
    }

    static class CategoriaViewHolder extends RecyclerView.ViewHolder {
        ImageView badgeCategoria;
        TextView nomeCategoria;
        TextView importoCategoria;

        public CategoriaViewHolder(@NonNull View itemView) {
            super(itemView);
            badgeCategoria = itemView.findViewById(R.id.badgeCategoria);
            nomeCategoria = itemView.findViewById(R.id.nomeCategoria);
            importoCategoria = itemView.findViewById(R.id.importoCategoria);
        }

        public void bind(Categoria categoria, OnCategoriaClickListener listener) {
            nomeCategoria.setText(categoria.getNome());
            badgeCategoria.setImageResource(categoria.getBadgeResId());
            importoCategoria.setText(String.valueOf(categoria.getImporto()));

            // Imposta il listener per il click
            itemView.setOnClickListener(v -> listener.onCategoriaClick(categoria));
        }
    }
}
