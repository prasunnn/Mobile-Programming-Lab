package com.example.mobileprogramminglab.lab4;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.example.mobileprogramminglab.R;

public class Lab4Q3ResultFragment extends Fragment {

    TextView tvResult;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // waits for the numbers sent by the input fragment
        getParentFragmentManager().setFragmentResultListener("boxData", this, (key, bundle) -> {
            double area = bundle.getDouble("area");
            double volume = bundle.getDouble("volume");
            tvResult.setText(String.format("Area: %.2f\nVolume: %.2f", area, volume));
        });
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.lab4_q3_result_fragment, container, false);
        tvResult = view.findViewById(R.id.tvResult);
        return view;
    }
}
