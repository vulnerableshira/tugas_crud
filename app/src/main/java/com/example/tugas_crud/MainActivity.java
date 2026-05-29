package com.example.tugas_crud;

import android.content.ContentValues;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEnglish, etIndonesia;

    Button btnSave;

    DictionaryDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        etEnglish = findViewById(R.id.etEnglish);
        etIndonesia = findViewById(R.id.etIndonesia);

        btnSave = findViewById(R.id.btnSave);

        dbHelper = new DictionaryDbHelper(this);

        btnSave.setOnClickListener(v -> saveWord());
    }

    private void saveWord() {

        String english = etEnglish.getText().toString().trim();
        String indonesia = etIndonesia.getText().toString().trim();

        if (english.isEmpty() || indonesia.isEmpty()) {

            Toast.makeText(this,
                    "Input cannot be empty",
                    Toast.LENGTH_SHORT).show();

            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(
                DictionaryDbHelper.COLUMN_ENGLISH,
                english
        );

        values.put(
                DictionaryDbHelper.COLUMN_INDONESIA,
                indonesia
        );

        long result = db.insert(
                DictionaryDbHelper.TABLE_NAME,
                null,
                values
        );

        if (result != -1) {

            Toast.makeText(this,
                    "Word Saved",
                    Toast.LENGTH_SHORT).show();

            etEnglish.setText("");
            etIndonesia.setText("");

        } else {

            Toast.makeText(this,
                    "Failed",
                    Toast.LENGTH_SHORT).show();
        }
    }

    public void viewAll(View view) {

        Intent intent = new Intent(
                this,
                WordListActivity.class
        );

        startActivity(intent);
    }
}