package com.dioerultrapror.calcpacky;

import android.content.*;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;
import androidx.appcompat.widget.AppCompatButton;

public class LoanEmiFragment extends Fragment {

    private EditText etAmount, etInterest, etTenure;
    private TextView txtResult;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private String resultText = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_loan_emi, container, false);

        etAmount = v.findViewById(R.id.etLoanAmount);
        etInterest = v.findViewById(R.id.etInterestRate);
        etTenure = v.findViewById(R.id.etTenure);
        txtResult = v.findViewById(R.id.txtEmiResult);

        btnCalc = v.findViewById(R.id.btnCalculateEmi);
        btnCopy = v.findViewById(R.id.btnCopyEmi);
        btnShare = v.findViewById(R.id.btnShareEmi);
        btnReset = v.findViewById(R.id.btnResetEmi);

        btnCalc.setOnClickListener(vw -> calculateEmi());
        btnCopy.setOnClickListener(vw -> copyResult());
        btnShare.setOnClickListener(vw -> shareResult());
        btnReset.setOnClickListener(vw -> reset());

        return v;
    }

    private void calculateEmi() {
        if (etAmount.getText().toString().isEmpty()
                || etInterest.getText().toString().isEmpty()
                || etTenure.getText().toString().isEmpty()) {
            Toast.makeText(getContext(), "Fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double P = Double.parseDouble(etAmount.getText().toString());
        double R = Double.parseDouble(etInterest.getText().toString()) / 1200;
        int N = Integer.parseInt(etTenure.getText().toString());

        double emi = (P * R * Math.pow(1 + R, N)) / (Math.pow(1 + R, N) - 1);
        double total = emi * N;

        resultText = "Monthly EMI: " + String.format("%.2f", emi)
                + "\nTotal Payable: " + String.format("%.2f", total);

        txtResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager cm =
                (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("EMI Result", resultText));
    }

    private void shareResult() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(i, "Share EMI"));
    }

    private void reset() {
        etAmount.setText("");
        etInterest.setText("");
        etTenure.setText("");
        txtResult.setText("EMI details will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}
