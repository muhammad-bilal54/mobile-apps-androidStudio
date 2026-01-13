package com.example.healthcareapp;

import android.content.Intent;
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

public class Signup extends AppCompatActivity {

    EditText edsignupname, edsignupemail, edsignuppassword, edconfirmpassword;
    Button btnsignup;
    TextView tvSignup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edsignupname = findViewById(R.id.editTextBookingName);
        edsignupemail = findViewById(R.id.editTextBookingEmail);
        edsignuppassword = findViewById(R.id.editTextPinCode);
        edconfirmpassword = findViewById(R.id.editTextAppFees);
        btnsignup = findViewById(R.id.buttonBooking);
        tvSignup = findViewById(R.id.textView3);

        tvSignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Signup.this, login.class));
            }
        });

        btnsignup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String username = edsignupname.getText().toString();
                String email = edsignupemail.getText().toString();
                String password = edsignuppassword.getText().toString();
                String confirmpassword = edconfirmpassword.getText().toString();
                Database db = new Database(getApplicationContext(), "healthcare", null, 1);
                if (username.length() == 0 || email.length() == 0 ||
                        password.length() == 0 || confirmpassword.length() == 0) {

                    Toast.makeText(getApplicationContext(),
                            "Please enter all fields", Toast.LENGTH_SHORT).show();

                } else {

                    if (password.equals(confirmpassword)) {

                        if (isValid(password)) {
                            db.signup(username, email, password);
                            Toast.makeText(getApplicationContext(),
                                    "Record Saved", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(Signup.this, login.class));
                        } else {
                            Toast.makeText(getApplicationContext(),
                                    "Password too weak", Toast.LENGTH_SHORT).show();
                        }

                    } else {
                        Toast.makeText(getApplicationContext(),
                                "Password does not match", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        });
    }   // ✅ onCreate CLOSED HERE

    // ✅ isValid is COMPLETELY SEPARATE
    public boolean isValid(String passwordhere) {

        int f1 = 0, f2 = 0, f3 = 0;

        if (passwordhere.length() < 8) {
            return false;
        } else {

            for (int p = 0; p < passwordhere.length(); p++) {
                if (Character.isLetter(passwordhere.charAt(p))) {
                    f1 = 1;
                    break;
                }
            }

            for (int r = 0; r < passwordhere.length(); r++) {
                if (Character.isDigit(passwordhere.charAt(r))) {
                    f2 = 1;
                    break;
                }
            }

            for (int s = 0; s < passwordhere.length(); s++) {
                char c = passwordhere.charAt(s);
                if (c >= 33 && c <= 64) {
                    f3 = 1;
                    break;
                }
            }

            return f1 == 1 && f2 == 1 && f3 == 1;
        }
    }
};