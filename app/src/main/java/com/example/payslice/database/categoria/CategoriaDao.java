package com.example.payslice.database.categoria;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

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

    @Query("SELECT nome FROM categoria WHERE id = :categoriaId LIMIT 1")
    String getCategoriaNomeById(int categoriaId);
/*
    @Query("UPDATE categoria SET importo = :importo WHERE id = :id")
    void updateImportoCategoria(int id, double importo);

 */
}