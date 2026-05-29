package com.example.tugas_crud;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.tugas_crud.DictionaryDbHelper;
import com.example.tugas_crud.R;

public class EditWordActivity extends AppCompatActivity {
    private EditText etEnglish, etIndonesia;
    private DictionaryDbHelper dbHelper;
    private int wordId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_word);

        dbHelper = new DictionaryDbHelper(this);
        etEnglish = findViewById(R.id.etEditEnglish);
        etIndonesia = findViewById(R.id.etEditIndonesia);
        Button btnUpdate = findViewById(R.id.btnUpdate);
        Button btnCancel = findViewById(R.id.btnCancel);

        // Mengambil data yang dikirim dari WordListActivity
        if (getIntent().hasExtra("WORD_ID")) {
            wordId = getIntent().getIntExtra("WORD_ID", -1);
            etEnglish.setText(getIntent().getStringExtra("WORD_ENGLISH"));
            etIndonesia.setText(getIntent().getStringExtra("WORD_INDONESIA"));
        }

        btnCancel.setOnClickListener(v -> finish());

        btnUpdate.setOnClickListener(v -> {
            String eng = etEnglish.getText().toString().trim();
            String ind = etIndonesia.getText().toString().trim();

            if (eng.isEmpty() || ind.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Panggil method update di dbHelper
            int rowsAffected = dbHelper.updateWord(wordId, eng, ind);
            if (rowsAffected > 0) {
                Toast.makeText(this, "Data berhasil diperbarui", Toast.LENGTH_SHORT).show();
                finish(); // Kembali ke halaman daftar
            } else {
                Toast.makeText(this, "Gagal memperbarui data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) dbHelper.close();
    }
}