package com.example.mobileprogramminglab.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab3Q5ChildActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab3_q5_child);

        EditText etReply = findViewById(R.id.etReply);
        Button btnSend = findViewById(R.id.btnSend);

        btnSend.setOnClickListener(v -> {
            Intent data = new Intent();
            data.putExtra("reply", etReply.getText().toString());
            setResult(RESULT_OK, data);
            finish();
        });
    }
}
