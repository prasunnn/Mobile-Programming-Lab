package com.example.mobileprogramminglab.lab3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab3Q4MainActivity extends AppCompatActivity {

    EditText etName, etAddress;
    RadioGroup rgGender;
    CheckBox cbReading, cbMusic, cbSports;
    Spinner spProgram;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab3_q4_main);

        etName = findViewById(R.id.etName);
        etAddress = findViewById(R.id.etAddress);
        rgGender = findViewById(R.id.rgGender);
        cbReading = findViewById(R.id.cbReading);
        cbMusic = findViewById(R.id.cbMusic);
        cbSports = findViewById(R.id.cbSports);
        spProgram = findViewById(R.id.spProgram);
        btnSubmit = findViewById(R.id.btnSubmit);

        String[] programs = {"BCA", "BIT", "BIM", "BSc CSIT"};
        spProgram.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, programs));

        btnSubmit.setOnClickListener(v -> {
            RadioButton selected = findViewById(rgGender.getCheckedRadioButtonId());

            String hobbies = "";
            if (cbReading.isChecked()) hobbies += "Reading ";
            if (cbMusic.isChecked()) hobbies += "Music ";
            if (cbSports.isChecked()) hobbies += "Sports ";

            Intent intent = new Intent(this, Lab3Q4DisplayActivity.class);
            intent.putExtra("name", etName.getText().toString());
            intent.putExtra("address", etAddress.getText().toString());
            intent.putExtra("gender", selected.getText().toString());
            intent.putExtra("hobbies", hobbies);
            intent.putExtra("program", spProgram.getSelectedItem().toString());
            startActivity(intent);
        });
    }
}
