package com.example.tugas_crud;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class WordListActivity extends AppCompatActivity {
    private RecyclerView rvWords;
    private WordAdapter adapter;
    private final List<Word> wordsList = new ArrayList<>();
    private DictionaryDbHelper dbHelper;
    private TextView tvEmpty;
    private SearchView searchView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_word_list);

        dbHelper = new DictionaryDbHelper(this);
        rvWords = findViewById(R.id.rvWords);
        tvEmpty = findViewById(R.id.tvEmpty);
        searchView = findViewById(R.id.searchView);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnDeleteSelected = findViewById(R.id.btnDeleteSelected);
        Button btnEditSelected = findViewById(R.id.btnEditSelected);

        rvWords.setLayoutManager(new LinearLayoutManager(this));
        adapter = new WordAdapter(wordsList, (word, position) -> {
            // Callback ketika item ditekan
        });
        rvWords.setAdapter(adapter);

        btnBack.setOnClickListener(v -> finish());
        btnDeleteSelected.setOnClickListener(v -> confirmDelete());
        btnEditSelected.setOnClickListener(v -> openEditScreen());

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.filter(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filter(newText);
                return true;
            }
        });

        loadWords();
    }

    private void confirmDelete() {
        Word selectedWord = adapter.getSelectedWord();
        if (selectedWord == null) {
            Toast.makeText(this, "Silakan pilih kata terlebih dahulu!", Toast.LENGTH_SHORT).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Hapus")
                .setMessage("Apakah Anda yakin ingin menghapus kata '" + selectedWord.getEnglish() + "'?")
                .setPositiveButton("Ya", (dialog, which) -> deleteSelected(selectedWord))
                .setNegativeButton("Tidak", null)
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    private void deleteSelected(Word word) {
        int deleted = dbHelper.deleteById(word.getId());
        if (deleted > 0) {
            Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
            loadWords();
            searchView.setQuery("", false);
        }
    }

    private void openEditScreen() {
        Word selectedWord = adapter.getSelectedWord();
        if (selectedWord == null) {
            Toast.makeText(this, "Silakan pilih kata yang ingin diubah!", Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(this, EditWordActivity.class);
        intent.putExtra("WORD_ID", selectedWord.getId());
        intent.putExtra("WORD_ENGLISH", selectedWord.getEnglish());
        intent.putExtra("WORD_INDONESIA", selectedWord.getIndonesia());
        startActivity(intent);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadWords();
    }

    private void loadWords() {
        if (dbHelper == null) return;
        List<Word> list = dbHelper.listAll();
        wordsList.clear();
        if (list != null) {
            wordsList.addAll(list);
        }
        adapter.updateData(wordsList);
        updateEmptyView();
    }

    private void updateEmptyView() {
        if (tvEmpty == null) return;
        tvEmpty.setVisibility(adapter.isEmpty() ? View.VISIBLE : View.GONE);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (dbHelper != null) dbHelper.close();
    }
}