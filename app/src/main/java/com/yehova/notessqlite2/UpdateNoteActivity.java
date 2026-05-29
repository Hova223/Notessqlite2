package com.yehova.notessqlite2;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.yehova.notessqlite2.databinding.ActivityUpdateNoteBinding;

public class UpdateNoteActivity extends AppCompatActivity {

    private ActivityUpdateNoteBinding binding;
    private NotesDatabaseHelper db;
    private int noteId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityUpdateNoteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = new NotesDatabaseHelper(this);

        noteId = getIntent().getIntExtra("note_id", -1);
        if (noteId == -1) {
            finish();
            return;
        }

        Note note = db.getNoteByID(noteId);
        if (note != null) {
            binding.updateTitleEditText.setText(note.getTitle());
            binding.updateContentEditText.setText(note.getContent());
        } else {
            finish();
            return;
        }

        binding.updateButton.setOnClickListener(v -> {
            String newTitle = binding.updateTitleEditText.getText().toString().trim();
            String newContent = binding.updateContentEditText.getText().toString().trim();

            if (newTitle.isEmpty() && newContent.isEmpty()) {
                Toast.makeText(this, "Note cannot be empty", Toast.LENGTH_SHORT).show();
                return;
            }

            Note updatedNote = new Note(noteId, newTitle, newContent);
            db.updateNote(updatedNote);
            Toast.makeText(this, "Changes Saved", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}