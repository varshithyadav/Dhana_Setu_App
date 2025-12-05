package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LumpsumCalculatorFragment extends AppCompatActivity {

    private EditText principalInput, rateInput, yearsInput;
    private Button calculateLumpsumBtn, btnBack;
    private TextView lumpsumResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_lumpsum_calculator); // Reusing the existing fragment layout

        principalInput = findViewById(R.id.lumpsumPrincipalInput);
        rateInput = findViewById(R.id.lumpsumRateInput);
        yearsInput = findViewById(R.id.lumpsumYearsInput);
        calculateLumpsumBtn = findViewById(R.id.calculateLumpsumBtn);
        lumpsumResult = findViewById(R.id.lumpsumResult);

        // Optional Back Button
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        calculateLumpsumBtn.setOnClickListener(v -> calculateLumpsum());
    }

    private void calculateLumpsum() {
        String principalStr = principalInput.getText().toString();
        String rateStr = rateInput.getText().toString();
        String yearsStr = yearsInput.getText().toString();

        if (principalStr.isEmpty() || rateStr.isEmpty() || yearsStr.isEmpty()) {
            lumpsumResult.setText("Please enter all fields.");
            return;
        }

        try {
            double principal = Double.parseDouble(principalStr);
            double rate = Double.parseDouble(rateStr);
            int years = Integer.parseInt(yearsStr);

            double maturityAmount = principal * Math.pow((1 + rate / 100), years);
            lumpsumResult.setText(String.format("Maturity Amount: ₹%.2f", maturityAmount));
        } catch (Exception e) {
            lumpsumResult.setText("Invalid input!");
        }
    }
}
