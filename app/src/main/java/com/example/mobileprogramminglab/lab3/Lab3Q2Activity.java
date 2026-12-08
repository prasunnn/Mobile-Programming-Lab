package com.example.mobileprogramminglab.lab3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab3Q2Activity extends AppCompatActivity {

    EditText etWeight, etHeight;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab3_q2);

        etWeight = findViewById(R.id.etWeight);
        etHeight = findViewById(R.id.etHeight);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> {
            if (etWeight.getText().toString().isEmpty() || etHeight.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter weight and height", Toast.LENGTH_SHORT).show();
                return;
            }
            double weight = Double.parseDouble(etWeight.getText().toString());
            double height = Double.parseDouble(etHeight.getText().toString());

            double bmi = weight / (height * height);

            String status;
            if (bmi < 18.5) {
                status = "Underweight";
            } else if (bmi < 25) {
                status = "Healthy weight";
            } else if (bmi < 30) {
                status = "Overweight";
            } else {
                status = "Obesity";
            }

            tvResult.setText(String.format("BMI: %.1f\nStatus: %s", bmi, status));
        });
    }
}
