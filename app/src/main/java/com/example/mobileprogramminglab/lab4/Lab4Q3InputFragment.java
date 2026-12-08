package com.example.mobileprogramminglab.lab4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.mobileprogramminglab.R;

public class Lab4Q3InputFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.lab4_q3_input_fragment, container, false);

        EditText etLength = view.findViewById(R.id.etLength);
        EditText etWidth = view.findViewById(R.id.etWidth);
        EditText etHeight = view.findViewById(R.id.etHeight);
        Button btnCompute = view.findViewById(R.id.btnCompute);

        btnCompute.setOnClickListener(v -> {
            if (etLength.getText().toString().isEmpty()
                    || etWidth.getText().toString().isEmpty()
                    || etHeight.getText().toString().isEmpty()) {
                Toast.makeText(getContext(), "Enter all values", Toast.LENGTH_SHORT).show();
                return;
            }

            double l = Double.parseDouble(etLength.getText().toString());
            double w = Double.parseDouble(etWidth.getText().toString());
            double h = Double.parseDouble(etHeight.getText().toString());

            double area = 2 * (l * w + w * h + h * l);
            double volume = l * w * h;

            Bundle result = new Bundle();
            result.putDouble("area", area);
            result.putDouble("volume", volume);
            getParentFragmentManager().setFragmentResult("boxData", result);
        });

        return view;
    }
}
