package com.example.payslice.database;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.payslice.R;
import com.example.payslice.model.Categoria;

import com.example.payslice.model.Conto;
import com.example.payslice.model.Transazione;
import com.example.payslice.util.DateTypeConverter;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Categoria.class, Conto.class, Transazione.class}, version = 7, exportSchema = false)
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
                            .addCallback(new RoomDatabase.Callback() {
                                @Override
                                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                                    super.onCreate(db);
                                    // Esegui seeding delle categorie
                                    new Thread(() -> {
                                        // Seeding delle categorie
                                        CategoriaDao categoriaDao = INSTANCE.categoriaDao();
                                        categoriaDao.insertCategorie(
                                                new Categoria("Altro", "spesa", R.drawable.badge_categoria_altro, 0),
                                                new Categoria("Abbigliamento", "spesa", R.drawable.badge_categoria_abbigliamento, 0),
                                                new Categoria("Benzina", "spesa", R.drawable.badge_categoria_benzina, 0),
                                                new Categoria("Casa", "spesa", R.drawable.badge_categoria_casa, 0),
                                                new Categoria("Cibo", "spesa", R.drawable.badge_categoria_pizza, 0),
                                                new Categoria("Istruzione", "spesa", R.drawable.badge_categoria_istruzione, 0),
                                                new Categoria("Regali", "spesa", R.drawable.badge_categoria_regali, 0),
                                                new Categoria("Ristorante", "spesa", R.drawable.badge_categoria_ristorante, 0),
                                                new Categoria("Salute", "spesa", R.drawable.badge_categoria_salute, 0),
                                                new Categoria("Sport", "spesa", R.drawable.badge_categoria_sport, 0),
                                                new Categoria("Trasporti", "spesa", R.drawable.badge_categoria_trasporti, 0),
                                                new Categoria("Vacanze", "spesa", R.drawable.badge_categoria_vacanze, 0),
                                                new Categoria("Altro", "entrata", R.drawable.badge_categoria_altro, 0),
                                                new Categoria("Investimenti", "entrata", R.drawable.badge_categoria_investimenti, 0),
                                                new Categoria("Regali", "entrata", R.drawable.badge_categoria_regali, 0),
                                                new Categoria("Stipendio", "entrata", R.drawable.badge_categoria_stipendio, 0)
                                        );
                                    }).start();
                                }
                            })
                            .fallbackToDestructiveMigration()  // Rimuovi e ricrea il DB in caso di cambiamenti di versione
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}
