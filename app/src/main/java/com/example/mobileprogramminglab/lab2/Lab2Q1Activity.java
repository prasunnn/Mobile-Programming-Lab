package com.example.mobileprogramminglab.lab2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab2Q1Activity extends AppCompatActivity {

    EditText etNumber1, etNumber2;
    Button btnMultiply, btnDivide;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab2_q1);

        etNumber1 = findViewById(R.id.etNumber1);
        etNumber2 = findViewById(R.id.etNumber2);
        btnMultiply = findViewById(R.id.btnMultiply);
        btnDivide = findViewById(R.id.btnDivide);
        tvResult = findViewById(R.id.tvResult);

        btnMultiply.setOnClickListener(v -> {
            if (etNumber1.getText().toString().isEmpty() || etNumber2.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show();
                return;
            }
            double a = Double.parseDouble(etNumber1.getText().toString());
            double b = Double.parseDouble(etNumber2.getText().toString());
            tvResult.setText("Product: " + (a * b));
        });

        btnDivide.setOnClickListener(v -> {
            if (etNumber1.getText().toString().isEmpty() || etNumber2.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show();
                return;
            }
            double a = Double.parseDouble(etNumber1.getText().toString());
            double b = Double.parseDouble(etNumber2.getText().toString());
            if (b == 0) {
                tvResult.setText("Cannot divide by zero");
                return;
            }
            tvResult.setText("Quotient: " + (a / b));
        });
    }
}
