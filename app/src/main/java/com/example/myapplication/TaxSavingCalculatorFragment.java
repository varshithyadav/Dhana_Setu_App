package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class TaxSavingCalculatorFragment extends AppCompatActivity {

    private EditText incomeInput, investmentInput;
    private Button calculateTaxBtn, btnBack;
    private TextView taxResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_tax_saving_calculator); // Using the existing layout

        incomeInput = findViewById(R.id.taxIncomeInput);
        investmentInput = findViewById(R.id.taxInvestmentInput);
        calculateTaxBtn = findViewById(R.id.calculateTaxBtn);
        taxResult = findViewById(R.id.taxResult);
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        btnBack = findViewById(R.id.btnBack); // Optional: handle back button
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        calculateTaxBtn.setOnClickListener(v -> calculateTaxSavings());
    }

    private void calculateTaxSavings() {
        try {
            double income = Double.parseDouble(incomeInput.getText().toString());
            double investment = Double.parseDouble(investmentInput.getText().toString());
            double maxDeduction = 150000; // Under Section 80C
            double deduction = Math.min(investment, maxDeduction);
            double taxableIncome = income - deduction;

            double taxSaved;
            if (income <= 250000) {
                taxSaved = 0;
            } else if (income <= 500000) {
                taxSaved = deduction * 0.05;
            } else if (income <= 1000000) {
                taxSaved = deduction * 0.20;
            } else {
                taxSaved = deduction * 0.30;
            }

            String result = String.format(
                    "Estimated Tax Saved: ₹%.2f\nNew Taxable Income: ₹%.2f",
                    taxSaved, taxableIncome
            );
            taxResult.setText(result);
        } catch (Exception e) {
            taxResult.setText("Invalid input!");
        }
    }
}
