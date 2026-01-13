package com.example.androidproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Adminlogin extends AppCompatActivity {

    // Define the correct username and password
    private static final String CORRECT_USERNAME = "ghouribot";
    private static final String CORRECT_PASSWORD = "ghouripodri";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adminlogin);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText usernameEditText = findViewById(R.id.editTextText3);
        EditText passwordEditText = findViewById(R.id.editText1);
        Button loginButton = findViewById(R.id.button1);

        loginButton.setOnClickListener(v -> {

            String enteredUsername = usernameEditText.getText().toString();
            String enteredPassword = passwordEditText.getText().toString();

            if (enteredUsername.equals(CORRECT_USERNAME) && enteredPassword.equals(CORRECT_PASSWORD)) {
                Toast.makeText(Adminlogin.this, "Login Successful", Toast.LENGTH_SHORT).show();
                Intent intent=new Intent(this,Adminpanel.class);
                startActivity(intent);
            } else {
                Toast.makeText(Adminlogin.this, "Invalid Username or Password", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
