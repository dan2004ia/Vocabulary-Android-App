package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

public class SplashScreen extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);

        SharedPreferences sp = getSharedPreferences("Users", MODE_PRIVATE);

        boolean firstRun = sp.getBoolean("firstRun", true);
        String username = sp.getString("username", "");

        new Handler().postDelayed(() -> {

            Intent intent;

            if (firstRun) {

                intent = new Intent(this, LoginActivity.class);
                sp.edit().putBoolean("firstRun", false).apply();
            } else if (username.isEmpty()) {
                intent = new Intent(this, LoginActivity.class);
            } else {
                intent = new Intent(this, MainActivity.class);
            }

            startActivity(intent);
            finish();

        }, 2000);
    }
}
