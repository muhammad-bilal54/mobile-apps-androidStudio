package com.example.androidproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.androidproject.R;

public class Adminpanel extends AppCompatActivity {
    String name[]={"Registerion information","Doctor information","pharmacy","apoinment information"};
    int image[]={R.drawable.info,R.drawable.info,R.drawable.widgets,R.drawable.calendar};
    ListView li;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adminpanel);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        li=findViewById(R.id.lis);
        customadapter cs=new customadapter(getApplicationContext(), name, image);
        li.setAdapter(cs);

        // Set OnClickListener for ListView items
        li.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Determine which item was clicked
                String selectedItem = name[position];

                // Start a new activity based on the selected item
                switch (selectedItem) {
                    case "Registerion information":
                        startActivity(new Intent(Adminpanel.this, reginfo.class));
                        break;
                    case "Doctor information":
                        startActivity(new Intent(Adminpanel.this, docinfo.class));
                        break;
                    case "pharmacy":
                        startActivity(new Intent(Adminpanel.this, phar.class));
                        break;
                    case "apoinment information":
                        startActivity(new Intent(Adminpanel.this, appio.class));
                        break;
                    default:
                        break;
                }
            }
        });
    }
}
