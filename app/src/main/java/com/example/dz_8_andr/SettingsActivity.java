package com.example.dz_8_andr;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.dz_8_andr.R;

public class SettingsActivity extends AppCompatActivity {

    Switch sound;
    Spinner difficulty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);

        sound = findViewById(R.id.soundSwitch);
        difficulty = findViewById(R.id.spinnerDifficulty);
        Button save = findViewById(R.id.btnSave);

        String[] levels = {"Easy", "Medium", "Hard"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, levels);
        difficulty.setAdapter(adapter);

        load();

        save.setOnClickListener(v -> {
            SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);
            prefs.edit()
                    .putBoolean("sound", sound.isChecked())
                    .putString("difficulty", difficulty.getSelectedItem().toString())
                    .apply();

            Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
        });
    }

    private void load() {
        SharedPreferences prefs = getSharedPreferences("settings", MODE_PRIVATE);

        sound.setChecked(prefs.getBoolean("sound", true));

        String level = prefs.getString("difficulty", "Easy");
        int pos = ((ArrayAdapter) difficulty.getAdapter()).getPosition(level);
        difficulty.setSelection(pos);
    }
}