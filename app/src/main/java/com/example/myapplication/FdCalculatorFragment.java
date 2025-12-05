package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class FdCalculatorFragment extends AppCompatActivity {

    private EditText principalInput, rateInput, yearsInput;
    private Button calculateButton, btnBack;
    private TextView fdResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_fd_calculator); // ✅ Using the same XML layout

        principalInput = findViewById(R.id.principalInput);
        rateInput = findViewById(R.id.rateInput);
        yearsInput = findViewById(R.id.yearsInput);
        calculateButton = findViewById(R.id.calculateFdBtn);
        fdResult = findViewById(R.id.fdResult);
        btnBack = findViewById(R.id.btnBack); // Make sure this button exists in XML

        calculateButton.setOnClickListener(v -> calculateFD());

        btnBack.setOnClickListener(v -> finish()); // Back to previous activity
    }

    private void calculateFD() {
        try {
            double principal = Double.parseDouble(principalInput.getText().toString());
            double rate = Double.parseDouble(rateInput.getText().toString());
            int years = Integer.parseInt(yearsInput.getText().toString());

            double maturity = principal * Math.pow((1 + rate / 100), years);
            fdResult.setText(String.format("Maturity Value: ₹%.2f", maturity));
        } catch (Exception e) {
            fdResult.setText("Invalid input!");
        }
    }
}