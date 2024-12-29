package com.example.payslice.ui.categorie;

public class Categoria {
    private String nome;
    private String tipo;
    private int badgeResId;
    private float importo;

    public Categoria(String nome, String tipo, int badgeResId, float importo) {
        this.nome = nome;
        this.tipo = tipo;
        this.badgeResId = badgeResId;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public int getBadgeResId() {
        return badgeResId;
    }

    public float getImporto() {
        return importo;
    }
}
