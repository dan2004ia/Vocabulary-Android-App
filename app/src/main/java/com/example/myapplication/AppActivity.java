package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar; // <-- تأكدي من وجود هذا الاستيراد

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView; // <-- 1. إضافة استيراد ImageView
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Random;

public class AppActivity extends AppCompatActivity {

     private static class Word {
        String englishWord;
        String arabicMeaning;
        int imageId;

        Word(String englishWord, String arabicMeaning, int imageId) {
            this.englishWord = englishWord;
            this.arabicMeaning = arabicMeaning;
            this.imageId = imageId;
        }
    }

    private ArrayList<Word> vocabularyList = new ArrayList<>();
    private TextView text_word;
    private TextView text_meaning;
    private ImageView image_word;
    private final Random random = new Random();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app);

         Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

         SharedPreferences prefs = getSharedPreferences(SettingActivity.PREFS_NAME, MODE_PRIVATE);
        boolean hasCompletedSetup = prefs.getBoolean("HAS_COMPLETED_SETUP", false);
        if (!hasCompletedSetup) {
            Intent intent = new Intent(this, SettingActivity.class);
            startActivity(intent);
            finish();
            return;
        }

         populateVocabulary();
        text_word = findViewById(R.id.text_word);
        text_meaning = findViewById(R.id.text_meaning);
        image_word = findViewById(R.id.image_word);
        Button btn_next = findViewById(R.id.btn_next);

        btn_next.setOnClickListener(v -> showRandomWord());
        showRandomWord();
    }

     private void populateVocabulary() {

         vocabularyList.add(new Word("Table", "طاولة", R.drawable.img1));
        vocabularyList.add(new Word("Book", "كتاب", R.drawable.img3));
        vocabularyList.add(new Word("Sky", "سماء", R.drawable.img2));
        vocabularyList.add(new Word("Stars", "نجوم", R.drawable.img5));
        vocabularyList.add(new Word("School", "مدرسة", R.drawable.img4));
    }

     private void showRandomWord() {
        if (vocabularyList.isEmpty()) return;
        int randomIndex = random.nextInt(vocabularyList.size());
        Word currentWord = vocabularyList.get(randomIndex);

         text_word.setText(currentWord.englishWord);
        text_meaning.setText(currentWord.arabicMeaning);

         image_word.setImageResource(currentWord.imageId);
    }
}
