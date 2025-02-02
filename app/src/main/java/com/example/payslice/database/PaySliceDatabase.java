package com.example.payslice.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.example.payslice.database.categoria.CategoriaDao;
import com.example.payslice.database.conto.ContoDao;
import com.example.payslice.database.transazione.TransazioneDao;
import com.example.payslice.model.Categoria;

import com.example.payslice.model.Conto;
import com.example.payslice.model.Transazione;
import com.example.payslice.util.DateTypeConverter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Categoria.class, Conto.class, Transazione.class}, version = 5, exportSchema = false)
@TypeConverters(DateTypeConverter.class)
public abstract class PaySliceDatabase extends RoomDatabase {

    private static volatile PaySliceDatabase INSTANCE;
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    // Metodi per accedere ai DAO
    public abstract CategoriaDao categoriaDao();
    public abstract ContoDao contoDao();
    public abstract TransazioneDao transazioneDao();

    public static PaySliceDatabase getInstance(final Context context) {
        if (INSTANCE == null) {
            synchronized (PaySliceDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    PaySliceDatabase.class, "payslice_database")
                            .fallbackToDestructiveMigration()  // Rimuovi e ricrea il DB
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}