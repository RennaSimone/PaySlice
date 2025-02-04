package com.example.payslice.adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.payslice.R;
import com.example.payslice.model.Categoria;
import com.example.payslice.ui.home.activity.CategoriaSelezionataActivity;

import java.util.List;
import java.util.Locale;

public class CategoriaAdapter extends RecyclerView.Adapter<CategoriaAdapter.CategoriaViewHolder> {
    private List<Categoria> categorie;
    private OnCategoriaClickListener listener;
    private final boolean isSmallLayout;
    private int selectedPosition = -1; // Memorizza la posizione della categoria selezionata

    public interface OnCategoriaClickListener {
        void onCategoriaClick(Categoria categoria);
    }

    public CategoriaAdapter(OnCategoriaClickListener listener, boolean isSmallLayout) {
        this.listener = listener;
        this.isSmallLayout = isSmallLayout;
    }

    public void setCategorie(List<Categoria> categorie) {
        this.categorie = categorie;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public CategoriaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Se isSmallLayout è true, usa card_little_categoria, altrimenti usa card_categoria
        int layoutId = isSmallLayout ? R.layout.card_little_categoria : R.layout.card_categoria;
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new CategoriaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CategoriaViewHolder holder, int position) {
        Categoria categoria = categorie.get(position);
        holder.bind(categoria, position);
    }

    @Override
    public int getItemCount() {
        return categorie != null ? categorie.size() : 0;
    }

    public void setSelectedPosition (int position) {
        int previousSelectedPosition = selectedPosition;
        selectedPosition = position;
        notifyItemChanged(previousSelectedPosition);
        notifyItemChanged(selectedPosition);
    }

    public void setCategoriaSelezionata(int categoriaId) {
        if (categorie == null) return; // Evita NullPointerException

        for (int i = 0; i < categorie.size(); i++) {
            if (categorie.get(i).getId() == categoriaId) {
                setSelectedPosition(i); // Usa il metodo esistente per selezionare l'elemento
                break;
            }
        }
    }

    class CategoriaViewHolder extends RecyclerView.ViewHolder {
        ImageView badgeCategoria;
        TextView nomeCategoria;
        TextView importoCategoria;

        public CategoriaViewHolder(@NonNull View itemView) {
            super(itemView);
            badgeCategoria = itemView.findViewById(R.id.badgeCategoria);
            nomeCategoria = itemView.findViewById(R.id.nomeCategoria);
            // Se il layout è grande, trova anche il campo importoCategoria
            if (itemView.findViewById(R.id.importoCategoria) != null) {
                importoCategoria = itemView.findViewById(R.id.importoCategoria);
            }
        }

        public void bind(Categoria categoria, int position) {
            nomeCategoria.setText(categoria.getNome());
            badgeCategoria.setImageResource(categoria.getBadgeResId());

            // Se il layout è grande, mostra anche l'importo
            if (importoCategoria != null) {
                importoCategoria.setText(String.format(Locale.getDefault(), "€ %.2f", categoria.getImporto()));
            }
            else {
                /// Cambia il colore di sfondo se la categoria è selezionata
                if (position == selectedPosition) {
                    itemView.setBackgroundResource(R.drawable.selected_categoria); // Aggiungi il bordo per l'elemento selezionato
                } else {
                    itemView.setBackgroundResource(0); // Rimuovi il bordo quando non selezionato
                }
            }

            // Gestisci il click per selezionare la categoria
            itemView.setOnClickListener(v -> {
                setSelectedPosition(position);  // Cambia la selezione
                listener.onCategoriaClick(categoria);// Informa la Activity della selezione

            });
        }
    }
}