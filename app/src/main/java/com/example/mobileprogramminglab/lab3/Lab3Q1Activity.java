package com.example.mobileprogramminglab.lab3;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab3Q1Activity extends AppCompatActivity {

    private void show(String message) {
        Log.d("Lifecycle", message);
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab3_q1);
        show("onCreate");
    }

    @Override
    protected void onStart() {
        super.onStart();
        show("onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        show("onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        show("onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        show("onStop");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        show("onRestart");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        show("onDestroy");
    }
}
