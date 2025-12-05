package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NpsCalculatorFragment extends AppCompatActivity {

    private EditText monthlyInvestInput, yearsInput;
    private Button calculateNpsBtn, btnBack;
    private TextView npsResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_nps_calculator); // ✅ Using existing fragment layout

        monthlyInvestInput = findViewById(R.id.npsMonthlyInvestInput);
        yearsInput = findViewById(R.id.npsYearsInput);
        calculateNpsBtn = findViewById(R.id.calculateNpsBtn);
        npsResult = findViewById(R.id.npsResult);

        // Optional Back Button (only if added in XML)
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        calculateNpsBtn.setOnClickListener(v -> calculateNpsReturns());
    }

    private void calculateNpsReturns() {
        String monthlyInvestStr = monthlyInvestInput.getText().toString();
        String yearsStr = yearsInput.getText().toString();

        if (monthlyInvestStr.isEmpty() || yearsStr.isEmpty()) {
            npsResult.setText("Please enter all fields.");
            return;
        }

        try {
            double monthlyInvest = Double.parseDouble(monthlyInvestStr);
            int years = Integer.parseInt(yearsStr);

            double interestRate = 10; // Assumed average annual return
            int months = years * 12;
            double monthlyRate = interestRate / 12 / 100;

            double maturityAmount = monthlyInvest *
                    ((Math.pow(1 + monthlyRate, months) - 1) / monthlyRate) * (1 + monthlyRate);

            npsResult.setText(String.format("Estimated Corpus: ₹%.2f", maturityAmount));
        } catch (Exception e) {
            npsResult.setText("Invalid input!");
        }
    }
}
