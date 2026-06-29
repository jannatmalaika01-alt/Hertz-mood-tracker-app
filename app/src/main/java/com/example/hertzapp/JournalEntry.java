package com.example.hertzapp;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class JournalEntry {
    private String content;
    private String date;
    private String mood;

    public JournalEntry(String content, String mood) {
        this.content = content;
        this.mood = mood;
        this.date = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());
    }

    public String getContent() {
        return content;
    }

    public String getDate() {
        return date;
    }

    public String getMood() {
        return mood;
    }

    @Override
    public String toString() {
        return date + "\n" + "Mood: " + mood + "\n" + content + "\n";
    }
}