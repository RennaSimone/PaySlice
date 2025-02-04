package com.example.payslice.database.transazione;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.example.payslice.model.Transazione;

import java.util.List;

@Dao
public interface TransazioneDao {

    // Inserisce una transazione
    @Insert
    void insert(Transazione transazione);

    // Inserisce una lista di transazioni
    @Insert
    void insertAll(List<Transazione> transazioni);

    // Ottiene tutte le transazioni
    @Query("SELECT * FROM transazione")
    LiveData<List<Transazione>> getAllTransazioni();

    // Ottiene tutte le transazioni filtrate per categoria
    @Query("SELECT * FROM transazione WHERE categoriaId = :categoriaId")
    LiveData<List<Transazione>> getTransazioniByCategoriaId(int categoriaId);

    // Ottiene tutte le transazioni filtrate per conto
    @Query("SELECT * FROM transazione WHERE contoId = :contoId")
    LiveData<List<Transazione>> getTransazioniByContoId(int contoId);

    // Ottiene una transazione specifica tramite ID
    @Query("SELECT * FROM transazione WHERE id = :id")
    LiveData<Transazione> getTransazioneById(int id);

    @Query("SELECT t.*, c.badgeResId FROM transazione t " +
            "JOIN categoria c ON t.categoriaId = c.id")
    LiveData<List<Transazione>> getTransazioniConBadge();

    @Query("SELECT t.* FROM transazione t " +
            "JOIN categoria c ON t.categoriaId = c.id " +
            "WHERE c.tipo = :tipo")
    LiveData<List<Transazione>> getTransazioniByTipo(String tipo);

    // Aggiorna una transazione
    @Update
    void update(Transazione transazione);

    @Query("DELETE FROM transazione WHERE id = :transazioneId")
    void deleteById(int transazioneId);

    @Query("DELETE FROM transazione WHERE contoId = :contoId")
    void eliminaTransazioniByContoId(int contoId);
}



