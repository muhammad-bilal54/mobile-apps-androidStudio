package com.example.healthcareapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class LabTest extends AppCompatActivity {

    Button btnGoToCart, btnBack;
    private String[][] Packages= {
        {"Blood Test", "", "", "1500"},
        {"Urine Test", "", "", "800"},
        {"X-Ray", "", "", "3000"},
        {"ECG", "", "", "2500"},
            {"Full Body Checkup","","","2000"}
    };
    private String[] package_details = {
            "Blood Glucose Fasting\n" +
                    "Complete Hemogram\n" +
                    "HbA1c\n" +
                    "Iron Studies\n" +
                    "Kidney Function Test\n" +
                    "LDH Lactate Dehydrogenase, Serum\n" +
                    "Lipid Profile\n" +
                    "Liver Function Test",
            "Blood Glucose Fasting" ,
                    "COVID-19 Antibody - IgG",
                    "Thyroid Profile-Total (T3, T4 & TSH Ultra-sensitive)",
            "Complete Hemogram\n" +
                    "CRP (C Reactive Protein) Quantitative, Serum\n" +
                    "Iron Studies\n" +
                    "Kidney Function Test\n" +
                    "Vitamin D Total-25 Hydroxy\n" +
                    "Liver Function Test\n" +
                    "Lipid Profile"
    };
    HashMap<String, String> item;
    ArrayList<HashMap<String, String>> list;
    SimpleAdapter sa;
    ArrayList List;

    ListView listView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lab_test);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        btnGoToCart = findViewById(R.id.buttonLTDGoToCart);
        btnBack = findViewById(R.id.buttonLTDBack);
        listView = findViewById(R.id.ListViewLT);

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(LabTest.this, Home.class));
            }
        });
        List = new ArrayList();
        for (int i = 0; i < Packages.length; i++) {
            item = new HashMap<String, String>();
            item.put("line1", Packages[i][0]);
            item.put("line2", Packages[i][1]);
            item.put("line3", Packages[i][2]);
            item.put("line4", "cons fee:" + Packages[i][3]);
            item.put("line5", "");
            List.add(item);
        }

        sa = new SimpleAdapter(this, List,
                R.layout.multil_lines, new String[]{"line1", "line2","line3","line4","line5"},
                new int[]{R.id.line_a, R.id.line_b,R.id.line_c,R.id.line_d,R.id.line_e});

        listView.setAdapter(sa);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
        @Override
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
            Intent it = new Intent(LabTest.this, LTDetails.class);
            it.putExtra("text1", Packages[i][0]);
            it.putExtra("text2", package_details[i]);
            it.putExtra("text3", Packages[i][3]);
            startActivity(it);
        }
        });
        btnGoToCart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                android.widget.Toast.makeText(LabTest.this, "Button Clicked!", android.widget.Toast.LENGTH_SHORT).show();
                startActivity(new Intent(LabTest.this,CartLab.class));
            }}
        );


    }
}