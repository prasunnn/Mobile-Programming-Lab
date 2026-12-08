package com.example.mobileprogramminglab.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab3Q4DisplayActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab3_q4_display);

        TextView tvInfo = findViewById(R.id.tvInfo);
        Intent intent = getIntent();

        String info = "Name: " + intent.getStringExtra("name")
                + "\nAddress: " + intent.getStringExtra("address")
                + "\nGender: " + intent.getStringExtra("gender")
                + "\nHobbies: " + intent.getStringExtra("hobbies")
                + "\nProgram: " + intent.getStringExtra("program");

        tvInfo.setText(info);
    }
}
