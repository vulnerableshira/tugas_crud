package com.example.tugas_crud;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AddDataActivity extends AppCompatActivity {

    private EditText etEnglish, etIndonesia;
    private DictionaryDbHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_data);

        // Inisialisasi Database Helper dan View
        dbHelper = new DictionaryDbHelper(this);
        etEnglish = findViewById(R.id.etEnglish);
        etIndonesia = findViewById(R.id.etIndonesia);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnCancel = findViewById(R.id.btnCancel);

        //tombol Cancel untuk kembali ke halaman utama
        btnCancel.setOnClickListener(v -> finish());

        // tombol Save untuk menyimpan data ke SQLite
        btnSave.setOnClickListener(v -> {
            String english = etEnglish.getText().toString().trim();
            String indonesia = etIndonesia.getText().toString().trim();

            // Validasi input tidak boleh kosong
            if (english.isEmpty() || indonesia.isEmpty()) {
                Toast.makeText(this, "Semua kolom harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Proses simpan ke database SQLite

            long result = dbHelper.insertData(english, indonesia);

            if (result != -1) {
                Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show();
                finish(); // Menutup activity dan kembali setelah sukses
            } else {
                Toast.makeText(this, "Gagal menyimpan data!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) {
            dbHelper.close(); // Menutup koneksi database saat activity dihancurkan
        }
    }
}