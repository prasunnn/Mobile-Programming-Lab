package com.example.mobileprogramminglab.lab3;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab3Q3ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab3_q3_result);

        TextView tvResult = findViewById(R.id.tvResult);

        double principal = getIntent().getDoubleExtra("principal", 0);
        double rate = getIntent().getDoubleExtra("rate", 0);
        double time = getIntent().getDoubleExtra("time", 0);

        double simple = (principal * rate * time) / 100;
        double compound = principal * Math.pow(1 + rate / 100, time) - principal;

        tvResult.setText(String.format("Simple Interest: %.2f\nCompound Interest: %.2f", simple, compound));
    }
}
