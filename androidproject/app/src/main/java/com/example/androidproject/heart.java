package com.example.androidproject;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.FirebaseFirestore;

public class heart extends AppCompatActivity {

    private FirebaseFirestore db;
    private TextView[] bedTextViews;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_heart);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize Firebase
        db = FirebaseFirestore.getInstance();

        // Array to store TextViews for all beds
        bedTextViews = new TextView[12];
        bedTextViews[0] = findViewById(R.id.bedNo1);
        bedTextViews[1] = findViewById(R.id.bedNo2);
        bedTextViews[2] = findViewById(R.id.bedNo3);
        bedTextViews[3] = findViewById(R.id.bedNo4);
        bedTextViews[4] = findViewById(R.id.bedNo5);
        bedTextViews[5] = findViewById(R.id.bedNo6);
        bedTextViews[6] = findViewById(R.id.bedNo7);
        bedTextViews[7] = findViewById(R.id.bedNo8);
        bedTextViews[8] = findViewById(R.id.bedNo9);
        bedTextViews[9] = findViewById(R.id.bedNo10);
        bedTextViews[10] = findViewById(R.id.bedNo11);
        bedTextViews[11] = findViewById(R.id.bedNo12);

        // Set onClickListener for all beds
        for (int i = 0; i < bedTextViews.length; i++) {
            int finalI = i;
            bedTextViews[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // Change color to red
                    bedTextViews[finalI].setBackgroundColor(Color.RED);

                    // Update status in Firestore
                    updateBedStatus("Bed no " + (finalI + 1), "occupied");
                }
            });
        }
    }

    // Method to update bed status in Firestore
    private void updateBedStatus(String bedNumber, String status) {
        // Update Firestore document here
        // For simplicity, assuming you have a collection named "beds" with documents representing each bed
        // You can replace "beds" and the field name as per your Firestore structure
        db.collection("bed").document()
                .update("status", status)
                .addOnSuccessListener(aVoid -> {
                    // Update successful
                    showToast("Bed no " + bedNumber.substring(7) + " status updated!");
                })
                .addOnFailureListener(e -> {
                    // Handle failure
                    showToast("Bed no " + bedNumber.substring(7) + " is already occupied!");
                });
    }

    // Method to display toast message
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}

