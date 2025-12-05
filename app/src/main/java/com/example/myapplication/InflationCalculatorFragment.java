package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class InflationCalculatorFragment extends AppCompatActivity {

    private EditText presentValueInput, yearsInput, inflationRateInput;
    private Button calculateInflationBtn, btnBack;
    private TextView inflationResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_inflation_calculator); // ✅ Reusing existing layout

        presentValueInput = findViewById(R.id.presentValueInput);
        yearsInput = findViewById(R.id.yearsInput);
        inflationRateInput = findViewById(R.id.inflationRateInput);
        calculateInflationBtn = findViewById(R.id.calculateInflationBtn);
        inflationResult = findViewById(R.id.inflationResult);
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());


        btnBack = findViewById(R.id.btnBack); // Optional back button, ensure it's in XML

        calculateInflationBtn.setOnClickListener(v -> calculateFutureValue());
        btnBack.setOnClickListener(v -> finish()); // Ends activity
    }

    private void calculateFutureValue() {
        String presentStr = presentValueInput.getText().toString();
        String yearsStr = yearsInput.getText().toString();
        String rateStr = inflationRateInput.getText().toString();

        if (presentStr.isEmpty() || yearsStr.isEmpty() || rateStr.isEmpty()) {
            inflationResult.setText("Please enter all fields.");
            return;
        }

        try {
            double presentValue = Double.parseDouble(presentStr);
            int years = Integer.parseInt(yearsStr);
            double rate = Double.parseDouble(rateStr);

            double futureValue = presentValue * Math.pow((1 + rate / 100), years);

            inflationResult.setText(String.format("Future Value: ₹%.2f", futureValue));
        } catch (Exception e) {
            inflationResult.setText("Invalid input!");
        }
    }
}
