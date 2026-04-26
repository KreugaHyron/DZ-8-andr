package com.example.dz_8_andr;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.example.dz_8_andr.R;
import com.example.dz_8_andr.data.StorageManager;
import java.util.Random;

public class GameActivity extends AppCompatActivity {

    TextView question, scoreView;
    EditText answer;
    Button submit;

    int a, b, score = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        question = findViewById(R.id.question);
        answer = findViewById(R.id.answer);
        submit = findViewById(R.id.submit);
        scoreView = findViewById(R.id.score);

        generate();

        submit.setOnClickListener(v -> {
            String input = answer.getText().toString();

            if (!input.isEmpty()) {
                int user = Integer.parseInt(input);
                if (user == a + b) score++;
            }

            scoreView.setText("Score: " + score);
            answer.setText("");
            generate();
        });
    }

    private void generate() {
        a = new Random().nextInt(10);
        b = new Random().nextInt(10);
        question.setText(a + " + " + b + " = ?");
    }

    @Override
    protected void onPause() {
        super.onPause();

        String result = "Score: " + score;

        StorageManager.saveInternal(this, result);
        StorageManager.saveExternal(this, result);
    }
}