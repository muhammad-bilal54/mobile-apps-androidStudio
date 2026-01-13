package com.example.healthcareapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LTDetails extends AppCompatActivity {
    TextView tvpackagename,tvtotalcost;
    EditText eddetails;
    Button btnback,btncart;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ltdetails);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tvpackagename = findViewById(R.id.textViewCartTitle2);
        tvtotalcost = findViewById(R.id.textViewTotalCart);
        eddetails = findViewById(R.id.editTextTextCartMultiLine2);

        eddetails.setKeyListener(null);

        Intent intent = getIntent();
        tvpackagename.setText(intent.getStringExtra("text1"));
        eddetails.setText(intent.getStringExtra("text2"));
        tvtotalcost.setText(intent.getStringExtra("text3"));

        btnback = findViewById(R.id.buttonLTDBack);
        btnback.setOnClickListener(view -> {
            startActivity(new Intent(LTDetails.this, LabTest.class));
        });
        btncart = findViewById(R.id.buttonLTDGoToCart);
        btncart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                String username = sharedPreferences.getString("username","").toString();
                String product = tvpackagename.getText().toString();
                float price = Float.parseFloat(intent.getStringExtra("text3").toString());
                Database db = new Database(getApplicationContext(), "healthcare", null, 1);
                if(db.CheckCaryitem(username, product) == 1){
                    Toast.makeText(getApplicationContext(), "Product already in cart", Toast.LENGTH_SHORT).show();
                }
                else {
                    db.addtocart(username, product, String.valueOf(price), "lab");
                    Toast.makeText(getApplicationContext(), "Product added to cart", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(LTDetails.this, LabTest.class));
                }
            }
        });

    }
}