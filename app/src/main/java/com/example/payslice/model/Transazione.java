package com.example.payslice.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.example.payslice.util.DateTypeConverter;

import java.util.Date;

@Entity(tableName = "transazione")
@TypeConverters(DateTypeConverter.class)
public class Transazione {

    @PrimaryKey(autoGenerate = true)
    private int id;
    private String nome;
    private int categoriaId;  // Salviamo solo l'ID della categoria
    private int contoId;  // Salviamo solo l'ID del conto
    private Date data;
    private double importo;
 //   private int badgeResId;

    public Transazione() {}

    // Costruttore
    public Transazione(String nome, int categoriaId, int contoId, Date data, double importo /*, int badgeResId */ ) {
        this.nome = nome;
        this.categoriaId = categoriaId;
        this.contoId = contoId;
        this.data = data;
        this.importo = importo;
//        this.badgeResId = badgeResId;
    }

    // Getter e Setter
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(int categoriaId) {
        this.categoriaId = categoriaId;
    }

    public int getContoId() {
        return contoId;
    }

    public void setContoId(int contoId) {
        this.contoId = contoId;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public double getImporto() {
        return importo;
    }

    public void setImporto(double importo) {
        this.importo = importo;
    }
/*
    public int getBadgeResId() {
        return badgeResId;
    }

    public void setBadgeResId(int badgeResId) {
        this.badgeResId = badgeResId;
    }
*/
}