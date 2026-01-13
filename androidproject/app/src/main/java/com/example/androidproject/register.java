package com.example.androidproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class register extends AppCompatActivity {

    EditText usernameEditText, emailEditText, passwordEditText, confirmPasswordEditText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });

        // Initialize EditText fields
        usernameEditText = findViewById(R.id.editTextText);
        emailEditText = findViewById(R.id.editText);
        passwordEditText = findViewById(R.id.editText1);
        confirmPasswordEditText = findViewById(R.id.editText2);

        // Register button click listener
        findViewById(R.id.button).setOnClickListener(v -> registerUser());
    }
    FirebaseFirestore db = FirebaseFirestore.getInstance();
    private void registerUser() {
        String username = usernameEditText.getText().toString();
        String email = emailEditText.getText().toString();
        String password = passwordEditText.getText().toString();
        String confirmPassword = confirmPasswordEditText.getText().toString();

        if (!RegistrationValidator.isUsernameValid(username)) {
            showToast("Username must be 5 characters long.");
        } else if (!RegistrationValidator.isEmailValid(email)) {
            showToast("Invalid email format.");
        } else if (!RegistrationValidator.isPasswordValid(password)) {
            showToast("Password must be at least 6 characters long and contain at least 1 uppercase letter, 1 symbol, and 1 number.");
        } else if (!RegistrationValidator.doPasswordsMatch(password, confirmPassword)) {
            showToast("Password and confirm password do not match.");
        } else {
            // Registration successful, store user data in Firestore
            Map<String, Object> userData = new HashMap<>();
            userData.put("username", username);
            userData.put("email", email);
            userData.put("password", password);
            userData.put("confirmpassword", confirmPassword);

            // Add user data to Firestore
            db.collection("users").document()
                    .set(userData)
                    .addOnSuccessListener(aVoid -> {
                        // Data successfully written
                        showToast("Registration successful!");
                        Intent intent = new Intent(this, menu.class);
                        startActivity(intent);
                    })
                    .addOnFailureListener(e -> {
                        // Handle failure
                        showToast("Registration failed. Please try again.");
                    });
        }
    }


    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }


}
