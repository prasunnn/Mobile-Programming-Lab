package com.example.mobileprogramminglab.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab3Q3MainActivity extends AppCompatActivity {

    EditText etPrincipal, etRate, etTime;
    Button btnCalculate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab3_q3_main);

        etPrincipal = findViewById(R.id.etPrincipal);
        etRate = findViewById(R.id.etRate);
        etTime = findViewById(R.id.etTime);
        btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(v -> {
            if (etPrincipal.getText().toString().isEmpty()
                    || etRate.getText().toString().isEmpty()
                    || etTime.getText().toString().isEmpty()) {
                Toast.makeText(this, "Fill all the fields", Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, Lab3Q3ResultActivity.class);
            intent.putExtra("principal", Double.parseDouble(etPrincipal.getText().toString()));
            intent.putExtra("rate", Double.parseDouble(etRate.getText().toString()));
            intent.putExtra("time", Double.parseDouble(etTime.getText().toString()));
            startActivity(intent);
        });
    }
}
