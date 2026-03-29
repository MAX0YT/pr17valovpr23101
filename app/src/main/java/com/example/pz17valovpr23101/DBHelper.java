package com.example.pz17valovpr23101;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "stars_db";
    private static final int DATABASE_VERSION = 1;

    // Имя таблицы и названия колонок
    public static final String TABLE_STARS = "stars";
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_NAME = "name";
    public static final String COLUMN_TYPE = "type";
    public static final String COLUMN_MASS = "mass";
    public static final String COLUMN_TEMPERATURE = "temperature";

    // SQL-запрос для создания таблицы
    private static final String CREATE_TABLE_STARS =
            "CREATE TABLE " + TABLE_STARS + " (" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NAME + " TEXT NOT NULL, " +
                    COLUMN_TYPE + " TEXT NOT NULL, " +
                    COLUMN_MASS + " REAL NOT NULL, " +
                    COLUMN_TEMPERATURE + " INTEGER NOT NULL);";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_STARS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {


    }
}