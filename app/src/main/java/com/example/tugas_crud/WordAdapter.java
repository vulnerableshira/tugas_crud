package com.example.tugas_crud;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class WordAdapter extends RecyclerView.Adapter<WordAdapter.WordViewHolder> {

    private List<Word> originalList;
    private List<Word> filteredList;
    private int selectedPosition = -1;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Word word, int position);
    }

    public WordAdapter(List<Word> wordList, OnItemClickListener listener) {
        this.originalList = wordList;
        this.filteredList = new ArrayList<>(wordList);
        this.listener = listener;
        sortAZ();
    }

    @NonNull
    @Override
    public WordViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_word, parent, false);
        return new WordViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull WordViewHolder holder, int position) {
        Word word = filteredList.get(position);
        holder.tvWordEntry.setText(word.getEnglish() + " → " + word.getIndonesia());

        holder.radioButton.setChecked(position == selectedPosition);


        holder.itemView.setOnClickListener(v -> {
            int currentPos = holder.getAdapterPosition();
            if (currentPos != RecyclerView.NO_POSITION) {
                int previousSelected = selectedPosition;
                selectedPosition = currentPos;

                notifyItemChanged(previousSelected);
                notifyItemChanged(selectedPosition);

                if (listener != null) {
                    listener.onItemClick(filteredList.get(selectedPosition), selectedPosition);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return filteredList.size();
    }

    public Word getSelectedWord() {
        if (selectedPosition >= 0 && selectedPosition < filteredList.size()) {
            return filteredList.get(selectedPosition);
        }
        return null;
    }

    public void clearSelection() {
        int prev = selectedPosition;
        selectedPosition = -1;
        notifyItemChanged(prev);
    }

    public void filter(String text) {
        filteredList.clear();
        if (text.isEmpty()) {
            filteredList.addAll(originalList);
        } else {
            String query = text.toLowerCase().trim();
            for (Word item : originalList) {
                if (item.getEnglish().toLowerCase().contains(query) ||
                        item.getIndonesia().toLowerCase().contains(query)) {
                    filteredList.add(item);
                }
            }
        }
        sortAZ();
        clearSelection();
        notifyDataSetChanged();
    }

    public void sortAZ() {
        Collections.sort(filteredList, new Comparator<Word>() {
            @Override
            public int compare(Word w1, Word w2) {
                return w1.getEnglish().compareToIgnoreCase(w2.getEnglish());
            }
        });
    }

    public void updateData(List<Word> newList) {
        this.originalList = newList;
        this.filteredList = new ArrayList<>(newList);
        sortAZ();
        clearSelection();
        notifyDataSetChanged();
    }

    public boolean isEmpty() {
        return filteredList.isEmpty();
    }

    static class WordViewHolder extends RecyclerView.ViewHolder {
        TextView tvWordEntry;
        RadioButton radioButton;

        public WordViewHolder(@NonNull View itemView) {
            super(itemView);
            tvWordEntry = itemView.findViewById(R.id.tvWordEntry);
            radioButton = itemView.findViewById(R.id.radioButton);
        }
    }
}