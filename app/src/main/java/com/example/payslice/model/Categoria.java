package com.example.payslice.model;

public class Categoria {
    private String nome;
    private String tipo;
    private int badgeResId;
    private double importo;

    public Categoria(String nome, String tipo, int badgeResId, double importo) {
        this.nome = nome;
        this.tipo = tipo;
        this.badgeResId = badgeResId;
        this.importo = importo;
    }

    public void setNome() {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setTipo() {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setBadgeResId() {
        this.badgeResId = badgeResId;
    }

    public int getBadgeResId() {
        return badgeResId;
    }

    public void setImporto() {
        this.importo = importo;
    }

    public double getImporto() {
        return importo;
    }
}
