package com.example.myapplication;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText et_username, et_password;
    Button login_btn;
    SharedPreferences sp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        et_username = findViewById(R.id.et_username);
        et_password = findViewById(R.id.et_password);
        login_btn = findViewById(R.id.login_btn);

        sp = getSharedPreferences("Users", MODE_PRIVATE);

        login_btn.setOnClickListener(v -> {

            String user = et_username.getText().toString().trim();
            String pass = et_password.getText().toString().trim();

            if (user.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Enter all data", Toast.LENGTH_SHORT).show();
                return;
            }

            sp.edit()
                    .putString("username", user)
                    .putString("password", pass)
                    .apply();


            Intent intent = new Intent(LoginActivity.this, SplashScreen.class);
            startActivity(intent);
            finish();
        });
    }
}
