package com.example.mobileprogramminglab.lab1;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab1Q3Activity extends AppCompatActivity {

    EditText etNumber1, etNumber2;
    Button btnAdd;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab1_q3);

        etNumber1 = findViewById(R.id.etNumber1);
        etNumber2 = findViewById(R.id.etNumber2);
        btnAdd = findViewById(R.id.btnAdd);
        tvResult = findViewById(R.id.tvResult);

        btnAdd.setOnClickListener(v -> {
            if (etNumber1.getText().toString().isEmpty() || etNumber2.getText().toString().isEmpty()) {
                Toast.makeText(this, "Enter both numbers", Toast.LENGTH_SHORT).show();
                return;
            }
            double a = Double.parseDouble(etNumber1.getText().toString());
            double b = Double.parseDouble(etNumber2.getText().toString());
            tvResult.setText("Sum: " + (a + b));
        });
    }
}