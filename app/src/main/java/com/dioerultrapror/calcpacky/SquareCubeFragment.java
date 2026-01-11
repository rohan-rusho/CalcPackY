package com.dioerultrapror.calcpacky;

import android.content.*;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.*;
import android.widget.*;
import androidx.appcompat.widget.AppCompatButton;

public class SquareCubeFragment extends Fragment {

    private EditText etNumber;
    private TextView txtResult;
    private AppCompatButton btnCalc, btnCopy, btnShare, btnReset;
    private String resultText = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View v = inflater.inflate(R.layout.fragment_square_cube, container, false);

        etNumber = v.findViewById(R.id.etNumber);
        txtResult = v.findViewById(R.id.txtSquareCubeResult);

        btnCalc = v.findViewById(R.id.btnCalculateSquareCube);
        btnCopy = v.findViewById(R.id.btnCopySquareCube);
        btnShare = v.findViewById(R.id.btnShareSquareCube);
        btnReset = v.findViewById(R.id.btnResetSquareCube);

        btnCalc.setOnClickListener(vw -> calculate());
        btnCopy.setOnClickListener(vw -> copyResult());
        btnShare.setOnClickListener(vw -> shareResult());
        btnReset.setOnClickListener(vw -> reset());

        return v;
    }

    private void calculate() {
        if (etNumber.getText().toString().isEmpty()) {
            Toast.makeText(getContext(), "Enter a number", Toast.LENGTH_SHORT).show();
            return;
        }

        double n = Double.parseDouble(etNumber.getText().toString());
        double square = n * n;
        double cube = n * n * n;

        resultText = "Square: " + square + "\nCube: " + cube;
        txtResult.setText(resultText);

        btnCopy.setVisibility(View.VISIBLE);
        btnShare.setVisibility(View.VISIBLE);
    }

    private void copyResult() {
        ClipboardManager cm =
                (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
        cm.setPrimaryClip(ClipData.newPlainText("Square & Cube", resultText));
    }

    private void shareResult() {
        Intent i = new Intent(Intent.ACTION_SEND);
        i.setType("text/plain");
        i.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(i, "Share Result"));
    }

    private void reset() {
        etNumber.setText("");
        txtResult.setText("Square and cube will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}
