package com.example.payslice.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "conto")
public class Conto {

    public Conto() {}
    @PrimaryKey
    private int id;

    private String nome;
    private double importo;
    private boolean inTotale;

    public Conto(String nome, double importo, boolean inTotale) {
        this.id = generateUniqueId();
        this.nome = nome;
        this.importo = importo;
        this.inTotale = inTotale;
    }

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setImporto(double importo) {
        this.importo = importo;
    }

    public double getImporto() {
        return importo;
    }

    public void setInTotale(boolean inTotale) {
        this.inTotale = inTotale;
    }

    public boolean getInTotale() {
        return inTotale;
    }

    private int generateUniqueId() {
        return (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
    }

    @Override
    public String toString() {
        return nome; // Mostra il nome del conto nello Spinner
    }
}