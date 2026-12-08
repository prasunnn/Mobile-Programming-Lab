package com.example.mobileprogramminglab.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab3Q5MainActivity extends AppCompatActivity {

    TextView tvResult;
    Button btnOpenChild;

    // receives the result sent back by the child activity
    ActivityResultLauncher<Intent> childLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String reply = result.getData().getStringExtra("reply");
                    tvResult.setText("Result from child: " + reply);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab3_q5_main);

        tvResult = findViewById(R.id.tvResult);
        btnOpenChild = findViewById(R.id.btnOpenChild);

        btnOpenChild.setOnClickListener(v ->
                childLauncher.launch(new Intent(this, Lab3Q5ChildActivity.class)));
    }
}
