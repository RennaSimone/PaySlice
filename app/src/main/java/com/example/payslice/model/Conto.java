package com.example.payslice.model;

public class Conto {
    private String nome;
    private double importo;
    private boolean totale;

    public Conto(String nome, int badgeResId, double importo) {
        this.nome = nome;
        this.importo = importo;
    }

    public void setNome() {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setImporto() {
        this.importo = importo;
    }

    public double getImporto() {
        return importo;
    }

    public void setTotale() {
        this.totale = totale;
    }

    public boolean getTotale() {
        return totale;
    }
}

