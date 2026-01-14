package com.assignment.ebe;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerMonth;
    EditText edtUnit, edtRebate;
    TextView txtTotal, txtFinal;
    Button btnCalculate, btnHistory, btnAbout;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerMonth = findViewById(R.id.spinnerMonth);
        edtUnit = findViewById(R.id.edtUnit);
        edtRebate = findViewById(R.id.edtRebate);
        txtTotal = findViewById(R.id.txtTotal);
        txtFinal = findViewById(R.id.txtFinal);
        btnCalculate = findViewById(R.id.btnCalculate);
        btnHistory = findViewById(R.id.btnHistory);
        btnAbout = findViewById(R.id.btnAbout);

        dbHelper = new DBHelper(this);

        String[] months = {"Jan","Feb","Mar","Apr","May","Jun","Jul","Aug","Sep","Oct","Nov","Dec"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                months
        );
        spinnerMonth.setAdapter(adapter);

        btnCalculate.setOnClickListener(v -> calculateBill());

        btnHistory.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, HistoryActivity.class)));

        btnAbout.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AboutActivity.class)));
    }

    private void calculateBill() {
        if (edtUnit.getText().toString().isEmpty()) {
            edtUnit.setError("Please enter electricity unit");
            return;
        }

        int unit = Integer.parseInt(edtUnit.getText().toString());
        double rebate = 0;

        if (!edtRebate.getText().toString().isEmpty()) {
            rebate = Double.parseDouble(edtRebate.getText().toString());
        }

        if (rebate < 0 || rebate > 5) {
            edtRebate.setError("Rebate must be between 0% and 5%");
            return;
        }

        double total = calculateTotal(unit);
        double finalCost = total - (total * rebate / 100);

        txtTotal.setText(String.format("Total Charges: RM %.2f", total));
        txtFinal.setText(String.format("Final Cost: RM %.2f", finalCost));

        dbHelper.insertBill(
                spinnerMonth.getSelectedItem().toString(),
                unit,
                total,
                rebate,
                finalCost
        );

        Toast.makeText(this, "Bill saved successfully", Toast.LENGTH_SHORT).show();
    }

    public static double calculateTotal(int units) {
        double total = 0;

        if (units <= 200) {
            total = units * 0.218;
        } else if (units <= 300) {
            total = (200 * 0.218) + ((units - 200) * 0.334);
        } else if (units <= 600) {
            total = (200 * 0.218) + (100 * 0.334) + ((units - 300) * 0.516);
        } else {
            total = (200 * 0.218) + (100 * 0.334) + (300 * 0.516) + ((units - 600) * 0.546);
        }
        return total;
    }
}
