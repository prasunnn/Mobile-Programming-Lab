package com.example.mobileprogramminglab.lab5;

import android.app.Dialog;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab5Q3Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab5_q3);

        Button button = findViewById(R.id.button);

        button.setOnClickListener(v -> {
            Dialog dialog = new Dialog(this);
            dialog.setContentView(R.layout.lab5_q3_dialog);
            dialog.show();
            dialog.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT);

            EditText principal = dialog.findViewById(R.id.principal);
            EditText rate = dialog.findViewById(R.id.rate);
            EditText time = dialog.findViewById(R.id.time);
            Button calculate = dialog.findViewById(R.id.calculate);
            TextView result = dialog.findViewById(R.id.result);

            calculate.setOnClickListener(view -> {
                if (principal.getText().toString().isEmpty()
                        || rate.getText().toString().isEmpty()
                        || time.getText().toString().isEmpty()) {
                    result.setText("Fill all the fields");
                    return;
                }

                double p = Double.parseDouble(principal.getText().toString());
                double r = Double.parseDouble(rate.getText().toString());
                double t = Double.parseDouble(time.getText().toString());

                double interest = (p * r * t) / 100;
                result.setText("Simple Interest: " + interest);
            });
        });
    }
}