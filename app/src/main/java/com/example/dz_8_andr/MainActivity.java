package com.example.dz_8_andr;

import static android.os.Build.VERSION_CODES_FULL.R;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button start = findViewById(R.id.btnStart);
        Button settings = findViewById(R.id.btnSettings);

        start.setOnClickListener(v ->
                startActivity(new Intent(this, GameActivity.class)));

        settings.setOnClickListener(v ->
                startActivity(new Intent(this, SettingsActivity.class)));
    }
}