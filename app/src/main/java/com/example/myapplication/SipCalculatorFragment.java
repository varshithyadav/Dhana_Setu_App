package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SipCalculatorFragment extends AppCompatActivity {

    private EditText sipMonthlyInput, sipRateInput, sipYearsInput;
    private Button calculateSipBtn, btnBack;
    private TextView sipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_sip_calculator); // Reusing fragment layout

        sipMonthlyInput = findViewById(R.id.sipMonthlyInput);
        sipRateInput = findViewById(R.id.sipRateInput);
        sipYearsInput = findViewById(R.id.sipYearsInput);
        calculateSipBtn = findViewById(R.id.calculateSipBtn);
        sipResult = findViewById(R.id.sipResult);
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
        btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        calculateSipBtn.setOnClickListener(v -> calculateSIPReturns());
    }

    private void calculateSIPReturns() {
        try {
            double monthlyInvestment = Double.parseDouble(sipMonthlyInput.getText().toString());
            double annualRate = Double.parseDouble(sipRateInput.getText().toString());
            int years = Integer.parseInt(sipYearsInput.getText().toString());

            int months = years * 12;
            double monthlyRate = annualRate / 12 / 100;
            double futureValue = monthlyInvestment *
                    ((Math.pow(1 + monthlyRate, months) - 1) / monthlyRate) *
                    (1 + monthlyRate);
            double totalInvestment = monthlyInvestment * months;
            double wealthGained = futureValue - totalInvestment;

            String result = String.format(
                    "Future Value: ₹%.2f\nTotal Investment: ₹%.2f\nWealth Gained: ₹%.2f",
                    futureValue, totalInvestment, wealthGained
            );

            sipResult.setText(result);
        } catch (Exception e) {
            sipResult.setText("Invalid input!");
        }
    }
}
