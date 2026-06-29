package com.example.hertzapp;

import android.app.AlertDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    EditText journalEntry;
    Button saveJournalBtn, moodBtn, viewJournalsBtn;
    ArrayList<String> journalList;
    SharedPreferences sharedPreferences;

    // Mood options
    String[] moods = {"😊 Happy", "🥰 Loved", "😌 Calm", "💪 Confident", "😴 Tired", "😢 Sad"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        journalEntry = findViewById(R.id.journalEntry);
        saveJournalBtn = findViewById(R.id.saveJournalBtn);
        moodBtn = findViewById(R.id.moodBtn);
        viewJournalsBtn = findViewById(R.id.viewJournalsBtn);

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("JournalPrefs", MODE_PRIVATE);
        journalList = new ArrayList<>();

        // Load saved journals
        loadJournals();

        // Save journal button
        saveJournalBtn.setOnClickListener(v -> {
            String entry = journalEntry.getText().toString().trim();
            if (entry.isEmpty()) {
                Toast.makeText(this, "Please write something first 💕", Toast.LENGTH_SHORT).show();
            } else {
                showMoodDialog(entry);
            }
        });

        // Mood button
        moodBtn.setOnClickListener(v -> {
            showMoodOnlyDialog();
        });

        // View journals button
        viewJournalsBtn.setOnClickListener(v -> {
            showJournalsDialog();
        });
    }

    private void showMoodDialog(String entry) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("🌸 How are you feeling?");
        builder.setItems(moods, (dialog, which) -> {
            String selectedMood = moods[which];

            // Create journal entry with date
            String date = java.text.DateFormat.getDateTimeInstance().format(new java.util.Date());
            String fullEntry = "📅 " + date + "\n😊 " + selectedMood + "\n📝 " + entry + "\n───────────";

            // Save to list
            journalList.add(fullEntry);
            saveJournals();

            // Clear input
            journalEntry.setText("");

            Toast.makeText(this, "Journal saved! 💕", Toast.LENGTH_SHORT).show();
        });
        builder.show();
    }

    private void showMoodOnlyDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("🌸 Today's Mood 🌸");
        builder.setItems(moods, (dialog, which) -> {
            String selectedMood = moods[which];
            Toast.makeText(this, "You're feeling " + selectedMood + " 💕", Toast.LENGTH_SHORT).show();
        });
        builder.show();
    }

    private void showJournalsDialog() {
        if (journalList.isEmpty()) {
            Toast.makeText(this, "No journal entries yet. Write your first one! 💕", Toast.LENGTH_SHORT).show();
            return;
        }

        // Convert ArrayList to array for dialog
        String[] journalArray = new String[journalList.size()];
        journalArray = journalList.toArray(journalArray);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("📖 My Journal History");
        builder.setItems(journalArray, (dialog, which) -> {
            // Show full entry when clicked
            String selectedEntry = journalList.get(which);
            viewFullEntry(selectedEntry);
        });
        builder.setPositiveButton("Close", null);
        builder.show();
    }

    private void viewFullEntry(String entry) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("📝 Journal Entry");
        builder.setMessage(entry);
        builder.setPositiveButton("OK", null);
        builder.show();
    }

    private void saveJournals() {
        // Convert ArrayList to Set for SharedPreferences
        Set<String> set = new HashSet<>(journalList);
        sharedPreferences.edit().putStringSet("journals", set).apply();
    }

    private void loadJournals() {
        Set<String> set = sharedPreferences.getStringSet("journals", new HashSet<>());
        journalList = new ArrayList<>(set);
    }
}