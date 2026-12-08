package com.example.mobileprogramminglab.lab4;

import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab4Q1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab4_q1);

        Button btnAddFragment = findViewById(R.id.btnAddFragment);

        btnAddFragment.setOnClickListener(v ->
                getSupportFragmentManager().beginTransaction()
                        .replace(R.id.dynamicFragmentContainer, new Lab4Q1DynamicFragment())
                        .commit());
    }
}
