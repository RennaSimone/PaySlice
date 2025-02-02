package com.example.payslice.database.conto;
import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.example.payslice.model.Conto;

import java.util.List;

@Dao
public interface ContoDao {

    @Insert
    void insert(Conto conto);

    @Update
    void update(Conto conto);

    @Query("DELETE FROM conto WHERE id = :contoId")
    void deleteById(int contoId);

    @Query("SELECT * FROM conto WHERE id = :contoId")
    LiveData<Conto> getContoById(int contoId);

    @Query("SELECT * FROM conto")
    LiveData<List<Conto>> getAllConti();

    @Query("UPDATE conto SET importo = importo + :importo WHERE id = :contoId")
    void aggiungiImportoAlConto(int contoId, double importo);

    @Query("UPDATE conto SET importo = importo - :importo WHERE id = :contoId")
    void sottraiImportoDalConto(int contoId, double importo);
}