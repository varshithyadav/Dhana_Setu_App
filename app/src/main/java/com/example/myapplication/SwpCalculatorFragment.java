package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SwpCalculatorFragment extends AppCompatActivity {

    private EditText totalCorpusInput, withdrawalInput;
    private Button calculateSwpBtn, btnBack;
    private TextView swpResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_swp_calculator); // Reusing existing layout

        totalCorpusInput = findViewById(R.id.swpCorpusInput);
        withdrawalInput = findViewById(R.id.swpWithdrawalInput);
        calculateSwpBtn = findViewById(R.id.calculateSwpBtn);
        swpResult = findViewById(R.id.swpResult);
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
        btnBack = findViewById(R.id.btnBack);
        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        calculateSwpBtn.setOnClickListener(v -> calculateSWP());
    }

    private void calculateSWP() {
        try {
            double corpus = Double.parseDouble(totalCorpusInput.getText().toString());
            double monthlyWithdrawal = Double.parseDouble(withdrawalInput.getText().toString());

            if (monthlyWithdrawal <= 0) {
                swpResult.setText("Withdrawal amount must be greater than 0");
                return;
            }

            int months = (int) (corpus / monthlyWithdrawal);
            double usedCorpus = months * monthlyWithdrawal;
            double remainingCorpus = corpus - usedCorpus;

            String result = String.format(
                    "Sustainable for %d months\nRemaining Corpus: ₹%.2f",
                    months, remainingCorpus
            );

            swpResult.setText(result);
        } catch (Exception e) {
            swpResult.setText("Invalid input!");
        }
    }
}
