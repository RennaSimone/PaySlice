package com.example.payslice.database;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.payslice.model.Conto;

@Database(entities = {Conto.class}, version = 2)
public abstract class ContoDatabase extends RoomDatabase {

    private static ContoDatabase instance;

    public abstract ContoDao contoDao();

    public static synchronized ContoDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            ContoDatabase.class, "conto_database")
                    .fallbackToDestructiveMigration() // Rimuove il vecchio database se cambia la versione
                    .build();
        }
        return instance;
    }
}

