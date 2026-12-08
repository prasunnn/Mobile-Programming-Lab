package com.example.mobileprogramminglab.lab2;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.mobileprogramminglab.R;

public class Lab2Q3Activity extends AppCompatActivity {

    EditText etName, etAddress, etPhone;
    RadioGroup rgGender;
    CheckBox cbReading, cbMusic, cbSports;
    Spinner spCountry;
    Button btnSubmit;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.lab2_q3);

        etName = findViewById(R.id.etName);
        etAddress = findViewById(R.id.etAddress);
        etPhone = findViewById(R.id.etPhone);
        rgGender = findViewById(R.id.rgGender);
        cbReading = findViewById(R.id.cbReading);
        cbMusic = findViewById(R.id.cbMusic);
        cbSports = findViewById(R.id.cbSports);
        spCountry = findViewById(R.id.spCountry);
        btnSubmit = findViewById(R.id.btnSubmit);
        tvResult = findViewById(R.id.tvResult);

        String[] countries = {"Nepal", "India", "USA", "UK"};
        spCountry.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, countries));

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString();
            String address = etAddress.getText().toString();
            String phone = etPhone.getText().toString();

            RadioButton selected = findViewById(rgGender.getCheckedRadioButtonId());
            String gender = selected.getText().toString();

            String hobbies = "";
            if (cbReading.isChecked()) hobbies += "Reading ";
            if (cbMusic.isChecked()) hobbies += "Music ";
            if (cbSports.isChecked()) hobbies += "Sports ";

            String country = spCountry.getSelectedItem().toString();

            String info = "Name: " + name + "\nAddress: " + address + "\nPhone: " + phone
                    + "\nGender: " + gender + "\nHobbies: " + hobbies + "\nCountry: " + country;

            tvResult.setText(info);
            Toast.makeText(this, info, Toast.LENGTH_LONG).show();
        });
    }
}
