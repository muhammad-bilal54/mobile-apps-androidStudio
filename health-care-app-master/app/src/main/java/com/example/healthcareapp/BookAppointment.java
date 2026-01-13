package com.example.healthcareapp;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Calendar;

public class BookAppointment extends AppCompatActivity {
 TextView tv;
 EditText ed1,ed2,ed3,ed4;
 private DatePickerDialog datePickerDialog;
private TimePickerDialog timePickerDialog;
private Button dateButton,timeButton,btnAppoint,btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_book_appointment);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tv  = findViewById(R.id.textViewBookingDetails);
        ed1 = findViewById(R.id.editTextBookingName);
        ed2 = findViewById(R.id.editTextBookingEmail);
        ed3 = findViewById(R.id.editTextPinCode);
        ed4 = findViewById(R.id.editTextAppFees);
        dateButton = findViewById(R.id.buttonDDate);
        timeButton = findViewById(R.id.buttonDDate2);
        btnAppoint = findViewById(R.id.buttonBooking);
        btnBack = findViewById(R.id.btnAppBack);


        ed1.setKeyListener(null);
        ed2.setKeyListener(null);
        ed3.setKeyListener(null);
        ed4.setKeyListener(null);

        Intent it = getIntent();
        String title = it.getStringExtra("text1");
        String text1 = it.getStringExtra("text2");
        String text2 = it.getStringExtra("text3");
        String text3 = it.getStringExtra("text4");
        String text4 = it.getStringExtra("text5");

        tv.setText(title);
        ed1.setText(text1);
        ed2.setText(text2);
        ed3.setText(text3);
        ed4.setText(text4+"/-Rs");

        initDatePicker();
        dateButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                datePickerDialog.show();
            }

        });
        initTimePicker();
        timeButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View view){
                timePickerDialog.show();
            }

        });
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                startActivity(new Intent(BookAppointment.this,DoctorDetails.class));
            }
        });
        btnAppoint.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Database db = new Database(getApplicationContext(), "healthcare", null, 1);
                SharedPreferences sharedPreferences = getSharedPreferences("shared_prefs", MODE_PRIVATE);
                String username = sharedPreferences.getString("username","").toString();
                if(db.checkAppointmentExists(username,ed1.getText().toString(),ed2.getText().toString(),ed3.getText().toString(),dateButton.getText().toString(),timeButton.getText().toString())==1){
                    Toast.makeText(getApplicationContext(), "Appointment Already Booked", Toast.LENGTH_SHORT).show();
                }
                else {
                    db.addOrder(username,ed1.getText().toString(),ed2.getText().toString(),ed3.getText().toString(),Integer.parseInt(ed3.getText().toString()),dateButton.getText().toString(),timeButton.getText().toString(),Float.parseFloat(ed4.getText().toString()),"appointment");
                    Toast.makeText(getApplicationContext(), "Appointment Booked", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(BookAppointment.this, Home.class));
                }
            }
        });




    }
    private void initDatePicker() {
        DatePickerDialog.OnDateSetListener dateSetListener =
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker datePicker, int i, int i1, int i2) {
                        i1 = i1 + 1;
                          dateButton.setText(i2 + "/" + i1 + "/" + i);
                    }
                };

        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);

        int style = AlertDialog.THEME_HOLO_DARK;
        datePickerDialog = new DatePickerDialog(
                this,
                style,
                dateSetListener,
                year,
                month,
                day
        );

        datePickerDialog.getDatePicker()
                .setMinDate(cal.getTimeInMillis() + 86400000);
    }
    private void initTimePicker() {

        TimePickerDialog.OnTimeSetListener timeSetListener =
                new TimePickerDialog.OnTimeSetListener() {
                    @Override
                    public void onTimeSet(TimePicker timePicker, int hourOfDay, int minute) {

                        timeButton.setText(hourOfDay + ":" + minute);
                    }
                };

        Calendar cal = Calendar.getInstance();
        int hour = cal.get(Calendar.HOUR_OF_DAY);
        int minute = cal.get(Calendar.MINUTE);

        int style = AlertDialog.THEME_HOLO_DARK;

        timePickerDialog = new TimePickerDialog(
                this,
                style,
                timeSetListener,
                hour,
                minute,
                true   // true = 24 hour format
        );
    }

}