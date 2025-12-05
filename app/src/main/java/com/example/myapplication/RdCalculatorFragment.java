package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RdCalculatorFragment extends AppCompatActivity {

    private EditText monthlyInvestInput, rateInput, yearsInput;
    private Button calculateRdBtn, btnBack;
    private TextView rdResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_rd_calculator); // Reusing fragment layout as activity layout

        monthlyInvestInput = findViewById(R.id.rdMonthlyInvestInput);
        rateInput = findViewById(R.id.rdRateInput);
        yearsInput = findViewById(R.id.rdYearsInput);
        calculateRdBtn = findViewById(R.id.calculateRdBtn);
        rdResult = findViewById(R.id.rdResult);

        // Optional back button handling
        btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        calculateRdBtn.setOnClickListener(v -> calculateRdReturns());
    }

    private void calculateRdReturns() {
        String monthlyStr = monthlyInvestInput.getText().toString();
        String rateStr = rateInput.getText().toString();
        String yearsStr = yearsInput.getText().toString();

        if (monthlyStr.isEmpty() || rateStr.isEmpty() || yearsStr.isEmpty()) {
            rdResult.setText("Please enter all fields.");
            return;
        }

        try {
            double monthlyInvestment = Double.parseDouble(monthlyStr);
            double annualRate = Double.parseDouble(rateStr);
            int years = Integer.parseInt(yearsStr);

            int months = years * 12;
            double monthlyRate = annualRate / 12 / 100;
            double maturityAmount = 0;

            for (int i = 0; i < months; i++) {
                maturityAmount += monthlyInvestment * Math.pow(1 + monthlyRate, months - i);
            }

            rdResult.setText(String.format("Maturity Amount: ₹%.2f", maturityAmount));
        } catch (Exception e) {
            rdResult.setText("Invalid input!");
        }
    }
}
