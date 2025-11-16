package com.example.zadanie_135;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "user_settings";
    private static final String KEY_USER_NAME = "user_name";

    private TextView welcomeText;
    private Button openSettingsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initialize_views();
        display_welcome_message();
        setup_settings_button();
    }


    private void initialize_views() {
        welcomeText = findViewById(R.id.welcomeText);
        openSettingsButton = findViewById(R.id.settingsButton);
    }


    private void display_welcome_message() {
        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String name = preferences.getString(KEY_USER_NAME, "");

        if (name.isEmpty()) {
            welcomeText.setText("Witaj, gościu!");
        } else {
            welcomeText.setText("Witaj, " + name + "!");
        }
    }


    private void setup_settings_button() {
        openSettingsButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }
}
