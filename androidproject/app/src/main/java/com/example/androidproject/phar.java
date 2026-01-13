package com.example.androidproject;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class phar extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_phar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        TableLayout tableLayout = findViewById(R.id.tableLayout);

        // Example data
        String[][] data = {
                {"panandole", "20", "01/01/2024"},
                {"", "30", "02/01/2024"},
                {"", "10", "03/01/2024"}
        };

        // Add each data row to the table
        for (String[] row : data) {
            addTableRow(tableLayout, row[0], row[1], row[2]);
        }
    }

    private void addTableRow(TableLayout tableLayout, String name, String specialist, String date) {
        TableRow tableRow = new TableRow(this);
        tableRow.setLayoutParams(new TableRow.LayoutParams(
                TableRow.LayoutParams.MATCH_PARENT,
                TableRow.LayoutParams.WRAP_CONTENT
        ));

        TextView nameTextView = new TextView(this);
        nameTextView.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1));
        nameTextView.setText(name);
        nameTextView.setGravity(Gravity.CENTER);
        tableRow.addView(nameTextView);

        TextView specialistTextView = new TextView(this);
        specialistTextView.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1));
        specialistTextView.setText(specialist);
        specialistTextView.setGravity(Gravity.CENTER);
        tableRow.addView(specialistTextView);

        TextView dateTextView = new TextView(this);
        dateTextView.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1));
        dateTextView.setText(date);
        dateTextView.setGravity(Gravity.CENTER);
        tableRow.addView(dateTextView);

        // Optional: Add a divider
        View divider = new View(this);
        divider.setLayoutParams(new TableRow.LayoutParams(
                TableRow.LayoutParams.MATCH_PARENT,
                1
        ));
        divider.setBackgroundColor(getResources().getColor(android.R.color.black));

        tableLayout.addView(tableRow);
        tableLayout.addView(divider);
    }
}