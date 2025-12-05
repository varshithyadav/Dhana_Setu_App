package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PpfCalculatorFragment extends AppCompatActivity {

    private EditText yearlyContributionInput, tenureInput;
    private Button calculatePpfBtn, btnBack;
    private TextView ppfResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_ppf_calculator); // Using the same layout

        yearlyContributionInput = findViewById(R.id.ppfYearlyContributionInput);
        tenureInput = findViewById(R.id.ppfTenureInput);
        calculatePpfBtn = findViewById(R.id.calculatePpfBtn);
        ppfResult = findViewById(R.id.ppfResult);

        // Optional: Back button if added to layout
        btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        calculatePpfBtn.setOnClickListener(v -> calculatePPFReturns());
    }

    private void calculatePPFReturns() {
        String yearlyStr = yearlyContributionInput.getText().toString();
        String tenureStr = tenureInput.getText().toString();

        if (yearlyStr.isEmpty() || tenureStr.isEmpty()) {
            ppfResult.setText("Please enter all fields.");
            return;
        }

        try {
            double yearlyContribution = Double.parseDouble(yearlyStr);
            int years = Integer.parseInt(tenureStr);
            double interestRate = 7.1; // Typical PPF interest rate
            double maturityAmount = 0;

            // Compound annually with yearly contributions
            for (int i = 1; i <= years; i++) {
                maturityAmount = (maturityAmount + yearlyContribution) * (1 + interestRate / 100);
            }

            ppfResult.setText(String.format("Maturity Amount: ₹%.2f", maturityAmount));
        } catch (Exception e) {
            ppfResult.setText("Invalid input!");
        }
    }
}
