package com.yehova.notessqlite2;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.yehova.notessqlite2.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private NotesDatabaseHelper db;
    private NotesAdapter notesAdapter;

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.addButton.setOnClickListener(v->{
            Intent intent = new Intent(MainActivity.this,
                    AddNoteActivity.class);
            startActivity(intent);
        });

        db = new NotesDatabaseHelper(this);
        notesAdapter = new NotesAdapter(db.getAllNotes(), this);

        binding.noteRecycleView.setLayoutManager(new LinearLayoutManager(this));
        binding.noteRecycleView.setAdapter(notesAdapter);
    }

    // Di dalam MainActivity.java
    @Override
    protected void onResume() {
        super.onResume();
        // Tambahkan pengecekan null agar tidak crash
        if (notesAdapter != null && db != null) {
            notesAdapter.refreshData(db.getAllNotes());
        }
    }

    private void refreshNotes() {
        notesAdapter.refreshData(db.getAllNotes());
    }
}