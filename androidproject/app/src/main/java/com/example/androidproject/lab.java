package com.example.androidproject;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.github.mikephil.charting.charts.LineChart;

import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.util.ArrayList;

public class lab extends AppCompatActivity {
    LineChart lineChart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab);

        lineChart = findViewById(R.id.testChart);

        // Sample Test Data (x = Test number, y = Result)
        ArrayList<Entry> entries = new ArrayList<>();
        entries.add(new Entry(1, 80));  // Test 1 result
        entries.add(new Entry(2, 65));  // Test 2 result
        entries.add(new Entry(3, 90));  // Test 3 result
        entries.add(new Entry(4, 70));  // Test 4 result
        entries.add(new Entry(5, 95));  // Test 5 result

        // Line dataset banao
        LineDataSet dataSet = new LineDataSet(entries, "Test Results");
        dataSet.setColor(getResources().getColor(android.R.color.holo_blue_dark));
        dataSet.setValueTextColor(getResources().getColor(android.R.color.black));
        dataSet.setLineWidth(2f);
        dataSet.setCircleRadius(5f);
        dataSet.setCircleColor(getResources().getColor(android.R.color.holo_red_dark));

        // Chart me data set karo
        LineData lineData = new LineData(dataSet);
        lineChart.setData(lineData);

        // Customize chart
        lineChart.getDescription().setText("Lab Test Progress");
        lineChart.getXAxis().setPosition(XAxis.XAxisPosition.BOTTOM);
        lineChart.getAxisRight().setEnabled(false);
        lineChart.animateY(1000);
    }
}
