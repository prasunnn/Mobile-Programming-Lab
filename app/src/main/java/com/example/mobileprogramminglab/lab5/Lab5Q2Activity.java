package com.example.mobileprogramminglab.lab5;

import android.os.Bundle;
import android.text.InputFilter;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab5Q2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab5_q2);

        Button button = findViewById(R.id.button);

        button.setOnClickListener(v -> {
            EditText number = new EditText(this);
            number.setHint("Enter a number (0 to 20)");
            number.setInputType(InputType.TYPE_CLASS_NUMBER);
            number.setFilters(new InputFilter[]{new InputFilter.LengthFilter(2)});

            new AlertDialog.Builder(this)
                    .setTitle("Factorial and Cube")
                    .setView(number)
                    .setPositiveButton("Calculate", (dialog, which) -> {
                        String input = number.getText().toString();
                        if (input.isEmpty()) {
                            Toast.makeText(this, "Enter a number", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        int n = Integer.parseInt(input);
                        if (n > 20) {
                            Toast.makeText(this, "Enter a number from 0 to 20", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        long factorial = 1;
                        for (int i = 1; i <= n; i++) {
                            factorial = factorial * i;
                        }
                        long cube = (long) n * n * n;

                        Toast.makeText(this, "Factorial: " + factorial + "\nCube: " + cube,
                                Toast.LENGTH_LONG).show();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }
}