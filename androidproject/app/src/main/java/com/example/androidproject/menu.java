package com.example.androidproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class menu extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // Method to handle exit button click
    public void exit(View view) {
        Intent intent = new Intent(this, login.class);
        startActivity(intent);
        // Finish the current activity to prevent the user from going back to the menu screen
        finish();
    }
    public void appo(View view){
        Intent intent = new Intent(this, appio.class);
        startActivity(intent);
        // Finish the current activity to prevent the user from going back to the menu screen
        finish();
    }
    public void ward(View view){
        Intent intent = new Intent(this, ward.class);
        startActivity(intent);
        // Finish the current activity to prevent the user from going back to the menu screen
        finish();
    }

}
