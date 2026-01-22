package com.example.pontooff1.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.pontooff1.dao.PontoDao;
import com.example.pontooff1.entidades.Ponto;

@Database(entities = {Ponto.class}, version = 1,exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase INSTANCE;

    public abstract PontoDao pontoDao();

    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "ponto_db"
            ).allowMainThreadQueries().build();
        }
        return INSTANCE;
    }
}