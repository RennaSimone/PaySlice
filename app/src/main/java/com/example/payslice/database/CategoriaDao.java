package com.example.payslice.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.payslice.model.Categoria;

import java.util.List;

@Dao
public interface CategoriaDao {

    @Insert
    void insertAll(List<Categoria> categorie);

    @Query("SELECT * FROM categoria")
    LiveData<List<Categoria>> getAllCategorie();

    @Query("SELECT * FROM categoria WHERE tipo = :tipo")
    LiveData<List<Categoria>> getCategorieByTipo(String tipo);

    @Query("SELECT * FROM categoria WHERE id = :categoriaId")
    LiveData<Categoria> getCategoriaById(int categoriaId);

    @Insert
    void insertCategorie(Categoria... categorie);

    @Query("UPDATE categoria SET importo = importo + :importo WHERE id = :categoriaId")
    void aggiornaImportoCategoria(int categoriaId, double importo);

    @Query("SELECT tipo FROM categoria WHERE id = :id")
    String getTipoById(int id);
}