package com.example.androidproject;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class appio extends AppCompatActivity {

    private EditText editTextDate;
    private Spinner spinnerItem1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_appio);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        spinnerItem1 = findViewById(R.id.spinnerItem1);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.disease_options, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerItem1.setAdapter(adapter);

        // Initialize the EditText for date and set click listener to show DatePickerDialog
        editTextDate = findViewById(R.id.editTextDate);
        editTextDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });

        // Handle button click
        Button submitButton = findViewById(R.id.submitButton);
        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Validate date and disease selection
                validateAppointment();
            }
        });
    }

    private void showDatePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        String selectedDate = (monthOfYear + 1) + "/" + dayOfMonth + "/" + year;
                        editTextDate.setText(selectedDate);
                    }
                }, year, month, day);
        datePickerDialog.show();
    }

    private void validateAppointment() {
        String dateStr = editTextDate.getText().toString();
        String disease = spinnerItem1.getSelectedItem().toString();

        if (dateStr.isEmpty() || disease.isEmpty()) {
            Toast.makeText(appio.this, "Please select a date and a disease", Toast.LENGTH_SHORT).show();
            return;
        }

        String[] dateParts = dateStr.split("/");
        int day = Integer.parseInt(dateParts[1]);

        String successMessage = "Appointment successfully";
        String failureMessage = "Today the doctor will check ";

        if (day >= 1 && day <= 7) {
            if (disease.equalsIgnoreCase("heart")) {
                Toast.makeText(this, successMessage, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, failureMessage + "Heart", Toast.LENGTH_SHORT).show();
            }
        } else if (day >= 8 && day <= 15) {
            if (disease.equalsIgnoreCase("liver")) {
                Toast.makeText(this, successMessage, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, failureMessage + "Liver", Toast.LENGTH_SHORT).show();
            }
        } else if (day >= 16 && day <= 21) {
            if (disease.equalsIgnoreCase("kidney")) {
                Toast.makeText(this, successMessage, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, failureMessage + "Kidney", Toast.LENGTH_SHORT).show();
            }
        } else if (day >= 22 && day <= 25) {
            if (disease.equalsIgnoreCase("eyes")) {
                Toast.makeText(this, successMessage, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, failureMessage + "Eyes", Toast.LENGTH_SHORT).show();
            }
        } else if (day >= 26 && day <= 30) {
            if (disease.equalsIgnoreCase("brain")) {
                Toast.makeText(this, successMessage, Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, failureMessage + "Brain", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Invalid date selected", Toast.LENGTH_SHORT).show();
        }
    }
}
