package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioGroup;

public class SettingActivity extends AppCompatActivity {

    public static final String PREFS_NAME = "VocabularyPrefs";
    public static final String TEXT_SIZE_KEY = "TEXT_SIZE";
    public static final String LANG_DIRECTION_KEY = "LANG_DIRECTION_IS_EN_TO_AR";

    private SharedPreferences sharedPreferences;
    private RadioGroup textSizeRadioGroup;
    private RadioGroup languageRadioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState ) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setting);

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        textSizeRadioGroup = findViewById(R.id.radio_group);
        languageRadioGroup = findViewById(R.id.radio_group_language);
        Button saveButton = findViewById(R.id.btn_save_settings);

        saveButton.setOnClickListener(v -> {

             saveSettings();
             SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean("HAS_COMPLETED_SETUP", true);
            editor.apply();


            Intent intent = new Intent(this, AppActivity.class);
            startActivity(intent);
            finish();
        });
    }


    private void saveSettings() {
        int selectedSizeId = textSizeRadioGroup.getCheckedRadioButtonId();
        String sizeName = (selectedSizeId == R.id.btn_small) ? "Small" : (selectedSizeId == R.id.btn_medium) ? "Medium" : "Large";

         int selectedLangId = languageRadioGroup.getCheckedRadioButtonId();
        boolean isEnToAr = (selectedLangId == R.id.btn_en_to_ar);

         SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(TEXT_SIZE_KEY, sizeName);
        editor.putBoolean(LANG_DIRECTION_KEY, isEnToAr);
        editor.apply();
    }
}
