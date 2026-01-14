package com.assignment.ebe;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import java.util.ArrayList;

public class HistoryActivity extends AppCompatActivity {

    ListView listView;
    Button btnBack;
    DBHelper dbHelper;
    ArrayList<Integer> billIds;
    ArrayList<String> billList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        listView = findViewById(R.id.listView);
        btnBack = findViewById(R.id.btnBack);
        dbHelper = new DBHelper(this);

        billList = new ArrayList<>();
        billIds = new ArrayList<>();

        Cursor cursor = dbHelper.getAllBills();

        while (cursor.moveToNext()) {
            billIds.add(cursor.getInt(0));
            billList.add(cursor.getString(1) + " - RM " +
                    String.format("%.2f", cursor.getDouble(5)));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                billList
        );
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            cursor.moveToPosition(position);

            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra("month", cursor.getString(1));
            intent.putExtra("unit", cursor.getInt(2));
            intent.putExtra("total", cursor.getDouble(3));
            intent.putExtra("rebate", cursor.getDouble(4));
            intent.putExtra("final", cursor.getDouble(5));
            startActivity(intent);
        });

        btnBack.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));
    }
}
