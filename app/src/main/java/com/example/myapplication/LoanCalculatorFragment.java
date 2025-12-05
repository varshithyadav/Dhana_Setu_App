package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LoanCalculatorFragment extends AppCompatActivity {

    private EditText loanAmountInput, emiInput, prepaymentInput;
    private Button calculateLoanBtn, btnBack;
    private TextView loanResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_loan_calculator); // ✅ Using existing layout

        loanAmountInput = findViewById(R.id.loanAmountInput);
        emiInput = findViewById(R.id.emiInput);
        prepaymentInput = findViewById(R.id.prepaymentInput);
        calculateLoanBtn = findViewById(R.id.calculateLoanBtn);
        loanResult = findViewById(R.id.loanResult);
        btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());

        btnBack = findViewById(R.id.btnBack); // 🔙 Back button reference

        calculateLoanBtn.setOnClickListener(v -> calculateLoanImpact());
        btnBack.setOnClickListener(v -> finish()); // 🔚 Closes activity
    }

    private void calculateLoanImpact() {
        String loanStr = loanAmountInput.getText().toString();
        String emiStr = emiInput.getText().toString();
        String prepaymentStr = prepaymentInput.getText().toString();

        if (loanStr.isEmpty() || emiStr.isEmpty() || prepaymentStr.isEmpty()) {
            loanResult.setText("Please enter all fields.");
            return;
        }

        try {
            double loanAmount = Double.parseDouble(loanStr);
            double emi = Double.parseDouble(emiStr);
            double prepayment = Double.parseDouble(prepaymentStr);

            double updatedLoan = loanAmount - prepayment;
            int monthsRemaining = (int) Math.ceil(updatedLoan / emi);

            loanResult.setText("New Loan Balance: ₹" + String.format("%.2f", updatedLoan) +
                    "\nRemaining Tenure: " + monthsRemaining + " months");
        } catch (Exception e) {
            loanResult.setText("Invalid input!");
        }
    }
}
