package com.example.mobileprogramminglab.lab4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import com.example.mobileprogramminglab.R;

public class Lab4Q2ProfitFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.lab4_q2_profit_fragment, container, false);

        EditText etCostPrice = view.findViewById(R.id.etCostPrice);
        EditText etSellingPrice = view.findViewById(R.id.etSellingPrice);
        Button btnCalculate = view.findViewById(R.id.btnCalculate);
        TextView tvResult = view.findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> {
            if (etCostPrice.getText().toString().isEmpty() || etSellingPrice.getText().toString().isEmpty()) {
                Toast.makeText(getContext(), "Enter both prices", Toast.LENGTH_SHORT).show();
                return;
            }

            double cp = Double.parseDouble(etCostPrice.getText().toString());
            double sp = Double.parseDouble(etSellingPrice.getText().toString());

            if (cp == 0) {
                tvResult.setText("Cost price cannot be zero");
                return;
            }

            if (sp > cp) {
                double profit = ((sp - cp) / cp) * 100;
                tvResult.setText(String.format("Profit: %.2f%%", profit));
            } else if (sp < cp) {
                double loss = ((cp - sp) / cp) * 100;
                tvResult.setText(String.format("Loss: %.2f%%", loss));
            } else {
                tvResult.setText("No profit, no loss");
            }
        });

        return view;
    }
}