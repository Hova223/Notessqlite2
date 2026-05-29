package com.yehova.notessqlite2;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.yehova.notessqlite2.databinding.ActivityAddNoteBinding;

public class AddNoteActivity extends AppCompatActivity {

    private ActivityAddNoteBinding binding;
    private NotesDatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityAddNoteBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(binding.main, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        db = new NotesDatabaseHelper(this);

        binding.saveButton.setOnClickListener(v -> {
            String title = binding.titleEditText.getText().toString().trim();
            String content = binding.contentEditText.getText().toString().trim();

            // Gunakan || (OR) - Jika salah satu kosong, tampilkan peringatan
            if (title.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Judul dan isi tidak boleh kosong", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                Note note = new Note(0, title, content);
                db.insertNote(note);

                // Tampilkan pesan TERLEBIH DAHULU, baru tutup halaman
                Toast.makeText(this, "Catatan Disimpan", Toast.LENGTH_SHORT).show();
                finish();
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(this, "Gagal menyimpan: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}