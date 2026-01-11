package com.dioerultrapror.calcpacky;

import android.content.*;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;
import androidx.appcompat.widget.AppCompatButton;

public class RatioFragment extends Fragment {

    private EditText etA, etB;
    private TextView txtResult;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private String resultText = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_ratio_simplifier, container, false);

        etA = v.findViewById(R.id.etRatioA);
        etB = v.findViewById(R.id.etRatioB);
        txtResult = v.findViewById(R.id.txtRatioResult);

        btnCalc = v.findViewById(R.id.btnSimplifyRatio);
        btnCopy = v.findViewById(R.id.btnCopyRatio);
        btnShare = v.findViewById(R.id.btnShareRatio);
        btnReset = v.findViewById(R.id.btnResetRatio);

        btnCalc.setOnClickListener(vw -> simplify());
        btnCopy.setOnClickListener(vw -> copyResult());
        btnShare.setOnClickListener(vw -> shareResult());
        btnReset.setOnClickListener(vw -> reset());

        return v;
    }

    private void simplify() {
        if (etA.getText().toString().isEmpty() || etB.getText().toString().isEmpty()) {
            Toast.makeText(getContext(), "Enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        int a = Integer.parseInt(etA.getText().toString());
        int b = Integer.parseInt(etB.getText().toString());

        int gcd = gcd(a, b);
        resultText = (a / gcd) + " : " + (b / gcd);

        txtResult.setText(resultText);
        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private void copyResult() {
        ClipboardManager cm =
                (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("Ratio", resultText));
    }

    private void shareResult() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(i, "Share Ratio"));
    }

    private void reset() {
        etA.setText("");
        etB.setText("");
        txtResult.setText("Simplified ratio will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}
