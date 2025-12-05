package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnEmi, btnSip, btnLumpsum, btnGoal, btnSwp, btnPpf, btnNps,
            btnFd, btnRd, btnLoan, btnInflation, btnTax;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Make sure activity_main.xml is correct

        // Initialize Buttons
        btnEmi = findViewById(R.id.btnEmi);
        btnSip = findViewById(R.id.btnSip);
        btnLumpsum = findViewById(R.id.btnLumpsum);
        btnGoal = findViewById(R.id.btnGoal);
        btnSwp = findViewById(R.id.btnSwp);
        btnPpf = findViewById(R.id.btnPpf);
        btnNps = findViewById(R.id.btnNps);
        btnFd = findViewById(R.id.btnFd);
        btnRd = findViewById(R.id.btnRd);
        btnLoan = findViewById(R.id.btnLoan);
        btnInflation = findViewById(R.id.btnInflation);
        btnTax = findViewById(R.id.btnTax);

        // Set onClickListeners
        btnEmi.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, EmiCalculator.class)));
        btnFd.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, FdCalculatorFragment.class)));
        btnSip.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, SipCalculatorFragment.class)));
        btnLumpsum.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, LumpsumCalculatorFragment.class)));
        btnGoal.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, GoalBasedCalculator.class)));
        btnSwp.setOnClickListener(v -> startActivity(new Intent(MainActivity.this,SwpCalculatorFragment .class)));
        btnPpf.setOnClickListener(v -> startActivity(new Intent(MainActivity.this,PpfCalculatorFragment .class)));
        btnNps.setOnClickListener(v -> startActivity(new Intent(MainActivity.this,NpsCalculatorFragment .class)));
        btnRd.setOnClickListener(v -> startActivity(new Intent(MainActivity.this,RdCalculatorFragment .class)));
        btnLoan.setOnClickListener(v -> startActivity(new Intent(MainActivity.this,LoanCalculatorFragment .class)));
        btnInflation.setOnClickListener(v -> startActivity(new Intent(MainActivity.this,InflationCalculatorFragment .class)));
        btnTax.setOnClickListener(v -> startActivity(new Intent(MainActivity.this,TaxSavingCalculatorFragment .class)));
    }
}