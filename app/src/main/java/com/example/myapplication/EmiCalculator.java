package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class EmiCalculator extends AppCompatActivity {

    private EditText loanAmount, interestRate, tenure;
    private Button calculateBtn, btnBack;
    private TextView emiResult, totalInterest, totalPayment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_emi_calculator); // ✅ Using same XML layout

        loanAmount = findViewById(R.id.loanAmount);
        interestRate = findViewById(R.id.interestRate);
        tenure = findViewById(R.id.tenure);
        calculateBtn = findViewById(R.id.calculateBtn);
        btnBack = findViewById(R.id.btnBack); // Button (not ImageButton)
        emiResult = findViewById(R.id.emiResult);
        totalInterest = findViewById(R.id.totalInterest);
        totalPayment = findViewById(R.id.totalPayment);

        calculateBtn.setOnClickListener(v -> calculateEMI());

        btnBack.setOnClickListener(v -> finish()); // finish() closes the current Activity
    }

    private void calculateEMI() {
        String loanStr = loanAmount.getText().toString();
        String rateStr = interestRate.getText().toString();
        String tenureStr = tenure.getText().toString();

        if (loanStr.isEmpty() || rateStr.isEmpty() || tenureStr.isEmpty()) {
            emiResult.setText("Please enter all fields.");
            return;
        }

        double principal = Double.parseDouble(loanStr);
        double annualRate = Double.parseDouble(rateStr);
        int months = Integer.parseInt(tenureStr);

        double monthlyRate = annualRate / 12 / 100;
        double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, months))
                / (Math.pow(1 + monthlyRate, months) - 1);
        double totalPay = emi * months;
        double totalInt = totalPay - principal;

        emiResult.setText(String.format("EMI: ₹%.2f", emi));
        totalInterest.setText(String.format("Total Interest: ₹%.2f", totalInt));
        totalPayment.setText(String.format("Total Payment: ₹%.2f", totalPay));
    }
}