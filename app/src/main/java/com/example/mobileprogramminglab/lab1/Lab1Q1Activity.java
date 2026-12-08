package com.example.mobileprogramminglab.lab1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab1Q1Activity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // change to lab1_q1_absolute or lab1_q1_constraint for the other layouts
        setContentView(R.layout.lab1_q1_constraint);
    }
}
