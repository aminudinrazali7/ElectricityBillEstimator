package com.assignment.ebe;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {

    TextView txtMonth, txtUnit, txtTotal, txtRebate, txtFinal;
    Button btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        txtMonth = findViewById(R.id.txtMonth);
        txtUnit = findViewById(R.id.txtUnit);
        txtTotal = findViewById(R.id.txtTotal);
        txtRebate = findViewById(R.id.txtRebate);
        txtFinal = findViewById(R.id.txtFinal);
        btnBack = findViewById(R.id.btnBack);

        Intent intent = getIntent();

        String month = intent.getStringExtra("month");
        int unit = intent.getIntExtra("unit", 0);
        double total = intent.getDoubleExtra("total", 0);
        double rebate = intent.getDoubleExtra("rebate", 0);
        double finalCost = intent.getDoubleExtra("final", 0);

        txtMonth.setText("Month: " + month);
        txtUnit.setText("Unit Used (kWh): " + unit);
        txtTotal.setText("Charges (RM): " + String.format("%.2f", total));
        txtRebate.setText("Rebate (%): " + rebate);
        txtFinal.setText("Total Charges (RM): " + String.format("%.2f", finalCost));

        btnBack.setOnClickListener(v ->
                startActivity(new Intent(DetailActivity.this, MainActivity.class)));
    }
}
