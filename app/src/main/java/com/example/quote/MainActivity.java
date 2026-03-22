package com.example.quote;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView textViewResult;
    Button buttonGetQuote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewResult = findViewById(R.id.textViewResult);
        buttonGetQuote = findViewById(R.id.buttonGetQuote);

        buttonGetQuote.setOnClickListener(v -> {
            ApiThread thread = new ApiThread(this);
            thread.start();
        });
    }
}