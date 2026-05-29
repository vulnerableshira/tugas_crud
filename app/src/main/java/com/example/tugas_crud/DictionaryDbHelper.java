package com.example.tugas_crud;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.tugas_crud.Word;

import java.util.ArrayList;
import java.util.List;

public class DictionaryDbHelper extends SQLiteOpenHelper {

    // DATABASE
    private static final String DATABASE_NAME = "dictionary.db";
    private static final int DATABASE_VERSION = 1;

    // TABLE
    public static final String TABLE_NAME = "dictionary";

    // COLUMN
    public static final String COLUMN_ID = "id";
    public static final String COLUMN_ENGLISH = "english";
    public static final String COLUMN_INDONESIA = "indonesia";

    public DictionaryDbHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE " + TABLE_NAME + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_ENGLISH + " TEXT, "
                + COLUMN_INDONESIA + " TEXT)";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);

        onCreate(db);
    }

    // =========================
    // LIST ALL
    // =========================
    public List<Word> listAll() {

        List<Word> result = new ArrayList<>();

        SQLiteDatabase db = getReadableDatabase();

        String[] columns = {
                COLUMN_ID,
                COLUMN_ENGLISH,
                COLUMN_INDONESIA
        };

        Cursor cursor = db.query(
                TABLE_NAME,
                columns,
                null,
                null,
                null,
                null,
                COLUMN_ENGLISH + " ASC"
        );

        if (cursor != null) {

            while (cursor.moveToNext()) {

                int id = cursor.getInt(
                        cursor.getColumnIndexOrThrow(COLUMN_ID)
                );

                String english = cursor.getString(
                        cursor.getColumnIndexOrThrow(COLUMN_ENGLISH)
                );

                String indonesia = cursor.getString(
                        cursor.getColumnIndexOrThrow(COLUMN_INDONESIA)
                );

                result.add(new Word(id, english, indonesia));
            }

            cursor.close();
        }

        return result;
    }

    // =========================
    // DELETE BY ID
    // =========================
    public int deleteById(int id) {

        SQLiteDatabase db = getWritableDatabase();

        return db.delete(
                TABLE_NAME,
                COLUMN_ID + " = ?",
                new String[]{String.valueOf(id)}
        );
    }


    public int updateWord(int id, String english, String indonesia) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ENGLISH, english);
        values.put(COLUMN_INDONESIA, indonesia);

        return db.update(TABLE_NAME, values, COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }


    public long insertData(String english, String indonesia) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ENGLISH, english);
        values.put(COLUMN_INDONESIA, indonesia);

        return db.insert(TABLE_NAME, null, values);
    }
}