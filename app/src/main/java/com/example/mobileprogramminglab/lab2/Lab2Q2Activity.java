package com.example.mobileprogramminglab.lab2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab2Q2Activity extends AppCompatActivity {

    EditText etLength, etBreadth;
    Button btnArea, btnPerimeter;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab2_q2);

        etLength = findViewById(R.id.etLength);
        etBreadth = findViewById(R.id.etBreadth);
        btnArea = findViewById(R.id.btnArea);
        btnPerimeter = findViewById(R.id.btnPerimeter);
        tvResult = findViewById(R.id.tvResult);

        btnArea.setOnClickListener(v -> {
            if (etLength.getText().toString().isEmpty() || etBreadth.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter length and breadth", Toast.LENGTH_SHORT).show();
                return;
            }
            double l = Double.parseDouble(etLength.getText().toString());
            double b = Double.parseDouble(etBreadth.getText().toString());
            tvResult.setText("Area: " + (l * b));
        });

        btnPerimeter.setOnClickListener(v -> {
            if (etLength.getText().toString().isEmpty() || etBreadth.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter length and breadth", Toast.LENGTH_SHORT).show();
                return;
            }
            double l = Double.parseDouble(etLength.getText().toString());
            double b = Double.parseDouble(etBreadth.getText().toString());
            tvResult.setText("Perimeter: " + (2 * (l + b)));
        });
    }
}
