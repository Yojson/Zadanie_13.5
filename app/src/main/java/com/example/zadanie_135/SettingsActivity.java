package com.example.zadanie_135;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "user_settings";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_NOTIFICATIONS_ENABLED = "notifications_enabled";

    private EditText nameInput;
    private Switch notificationsSwitch;
    private Button saveButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        initialize_views();
        load_saved_settings();
        setup_save_button();
    }


    private void initialize_views() {
        nameInput = findViewById(R.id.Name);
        notificationsSwitch = findViewById(R.id.switch1);
        saveButton = findViewById(R.id.Save);
    }


    private void load_saved_settings() {
        SharedPreferences preferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        String savedName = preferences.getString(KEY_USER_NAME, "");
        boolean notificationsEnabled = preferences.getBoolean(KEY_NOTIFICATIONS_ENABLED, false);

        nameInput.setText(savedName);
        notificationsSwitch.setChecked(notificationsEnabled);
    }


    private void setup_save_button() {
        saveButton.setOnClickListener(v -> save_settings());
    }


    private void save_settings() {
        String userName = nameInput.getText().toString();
        boolean notificationsEnabled = notificationsSwitch.isChecked();

        SharedPreferences.Editor editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit();
        editor.putString(KEY_USER_NAME, userName);
        editor.putBoolean(KEY_NOTIFICATIONS_ENABLED, notificationsEnabled);
        editor.apply();

        finish();
    }
}
