package com.dioerultrapror.calcpacky;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;
import androidx.appcompat.widget.AppCompatButton;

public class AverageFragment extends Fragment {

    private EditText etNumbers;
    private TextView txtResult;
    private AppCompatButton btnCalc, btnReset;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_average_calculator, container, false);

        etNumbers = v.findViewById(R.id.etNumbers);
        txtResult = v.findViewById(R.id.txtAverageResult);

        btnCalc = v.findViewById(R.id.btnCalculateAverage);
        btnReset = v.findViewById(R.id.btnResetAverage);

        btnCalc.setOnClickListener(vw -> calculate());
        btnReset.setOnClickListener(vw -> reset());

        return v;
    }

    private void calculate() {
        if (etNumbers.getText().toString().isEmpty()) {
            Toast.makeText(getContext(), "Enter numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] nums = etNumbers.getText().toString().split(",");
        double sum = 0;

        for (String s : nums) {
            sum += Double.parseDouble(s.trim());
        }

        double avg = sum / nums.length;
        txtResult.setText("Average: " + avg);
    }

    private void reset() {
        etNumbers.setText("");
        txtResult.setText("Average will appear here.");
    }
}
