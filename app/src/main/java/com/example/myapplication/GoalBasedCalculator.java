package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GoalBasedCalculator extends AppCompatActivity {

    private EditText goalAmountInput, timeInput;
    private Button calculateGoalBtn, btnBack;
    private TextView goalResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_goal_based_calculator); // ✅ Using same XML layout

        goalAmountInput = findViewById(R.id.goalAmountInput);
        timeInput = findViewById(R.id.timeInput);
        calculateGoalBtn = findViewById(R.id.calculateGoalBtn);
        btnBack = findViewById(R.id.btnBack); // Button (not ImageButton)
        goalResult = findViewById(R.id.goalResult);

        calculateGoalBtn.setOnClickListener(v -> calculateGoalInvestment());
        btnBack.setOnClickListener(v -> finish()); // finish() closes the current Activity
    }

    private void calculateGoalInvestment() {
        String goalStr = goalAmountInput.getText().toString();
        String timeStr = timeInput.getText().toString();

        if (goalStr.isEmpty() || timeStr.isEmpty()) {
            goalResult.setText("Please enter all fields.");
            return;
        }

        double goalAmount = Double.parseDouble(goalStr);
        int years = Integer.parseInt(timeStr);

        // Assuming 12% annual return
        double annualRate = 0.12;
        double monthlyRate = annualRate / 12;
        int months = years * 12;

        double sip = goalAmount * monthlyRate / (Math.pow(1 + monthlyRate, months) - 1);

        goalResult.setText(String.format("You need to invest ₹%.2f/month", sip));
    }
}
