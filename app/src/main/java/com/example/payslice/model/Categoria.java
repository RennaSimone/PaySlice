package com.example.payslice.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "categoria")
public class Categoria {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nome;
    private String tipo; // "spesa" o "entrata"
    private int badgeResId;
    private double importo; // Somma delle transazioni per questa categoria

    public Categoria(String nome, String tipo, int badgeResId, double importo) {
        this.nome = nome;
        this.tipo = tipo;
        this.badgeResId = badgeResId;
        this.importo = importo;
    }

    // Getter e Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public int getBadgeResId() { return badgeResId; }
    public void setBadgeResId(int badgeResId) { this.badgeResId = badgeResId; }

    public double getImporto() { return importo; }
    public void setImporto(double importo) { this.importo = importo; }
}

