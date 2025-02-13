package com.example.payslice.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

import com.example.payslice.util.DateTypeConverter;

import java.util.Date;

@Entity(tableName = "transazione")
@TypeConverters(DateTypeConverter.class)
public class Transazione {

    @PrimaryKey
    private int id;

    private String nome;
    private int categoriaId;
    private String tipo;
    private int contoId;
    private Date data;
    private double importo;

    public Transazione() {}

    // Costruttore
    public Transazione(String nome, int categoriaId, String tipo, int contoId, Date data, double importo ) {
        this.id = generateUniqueId();
        this.nome = nome;
        this.categoriaId = categoriaId;
        this.tipo = tipo;
        this.contoId = contoId;
        this.data = data;
        this.importo = importo;
    }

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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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

    private int generateUniqueId() {
        return (int) (System.currentTimeMillis() % Integer.MAX_VALUE);
    }
}

