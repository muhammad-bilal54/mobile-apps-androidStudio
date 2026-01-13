package com.example.androidproject;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;


import androidx.viewpager2.widget.ViewPager2;

public class CustomListView extends AppCompatActivity {

    ListView listView;
    //ViewPager2 viewPager;





    // Doctors data
    String[] doctors = {
            "Dr. Ali - Cardiologist",
            "Dr. Sara - Neurologist",
            "Dr. Ahmed - Orthopedic",
            "Dr. Ayesha - Pediatrician",
            "Dr. Hamza - Dermatologist"
    };

    // Images for slider
//    int[] sliderImages = {
//            R.drawable.c1,  // apni 3 images drawable me dalni hain
//            R.drawable.p2,
//            R.drawable.slider3
//    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_custom_list_view);

        // Initialize views
        listView = findViewById(R.id.listView);
       // viewPager = findViewById(R.id.homeViewPager);

        // Setup ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                doctors
        );
        listView.setAdapter(adapter);

        // Click listener for doctors
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String doctor = doctors[position];
                Toast.makeText(CustomListView.this, "Selected: " + doctor, Toast.LENGTH_SHORT).show();
            }
        });

        // Setup Slider
//        SliderImageAdapter sliderAdapter = new SliderImageAdapter(sliderImages);
//        viewPager.setAdapter(sliderAdapter);
    }
}
