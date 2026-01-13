package com.example.healthcareapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.HashMap;

public class DoctorDetails extends AppCompatActivity {
    private String[][] doctor_details1 = {
            {"Doctor Name : Ali Khan", "City Hospital", "0301-1234567","", "1500"},
            {"Doctor Name : Sara Ahmed", "Care Medical Center", "0302-2345678","", "2000"},
            {"Doctor Name : Usman Raza", "Life Line Hospital", "0303-3456789","", "1800"},
            {"Doctor Name : Ayesha Noor", "Health Plus Clinic", "0304-4567890","", "1700"},
            {"Doctor Name : Hamza Iqbal", "Prime Care Hospital", "0305-5678901","", "2200"}
    };
    private String[][] doctor_details2 = {
            {"Doctor Name : Ali Khan", "City Hospital", "0301-1234567","", "1500"},
            {"Doctor Name : Sara Ahmed", "Care Medical Center", "0302-2345678","", "2000"},
            {"Doctor Name : Usman Raza", "Life Line Hospital", "0303-3456789","", "1800"},
            {"Doctor Name : Ayesha Noor", "Health Plus Clinic", "0304-4567890","", "1700"},
            {"Doctor Name : Hamza Iqbal", "Prime Care Hospital", "0305-5678901","", "2200"}
    };private String[][] doctor_details3 = {
            {"Doctor Name : Ali Khan", "City Hospital", "0301-1234567","", "1500"},
            {"Doctor Name : Sara Ahmed", "Care Medical Center", "0302-2345678","", "2000"},
            {"Doctor Name : Usman Raza", "Life Line Hospital", "0303-3456789","", "1800"},
            {"Doctor Name : Ayesha Noor", "Health Plus Clinic", "0304-4567890","", "1700"},
            {"Doctor Name : Hamza Iqbal", "Prime Care Hospital", "0305-5678901","", "2200"}
    };private String[][] doctor_details4 = {
            {"Doctor Name : Ali Khan", "City Hospital", "0301-1234567","", "1500"},
            {"Doctor Name : Sara Ahmed", "Care Medical Center", "0302-2345678","", "2000"},
            {"Doctor Name : Usman Raza", "Life Line Hospital", "0303-3456789","", "1800"},
            {"Doctor Name : Ayesha Noor", "Health Plus Clinic", "0304-4567890","", "1700"},
            {"Doctor Name : Hamza Iqbal", "Prime Care Hospital", "0305-5678901","", "2200"}
    };private String[][] doctor_details5 = {
            {"Doctor Name : Ali Khan", "City Hospital", "0301-1234567","", "1500"},
            {"Doctor Name : Sara Ahmed", "Care Medical Center", "0302-2345678","", "2000"},
            {"Doctor Name : Usman Raza", "Life Line Hospital", "0303-3456789","", "1800"},
            {"Doctor Name : Ayesha Noor", "Health Plus Clinic", "0304-4567890","", "1700"},
            {"Doctor Name : Hamza Iqbal", "Prime Care Hospital", "0305-5678901","", "2200"}
    };
    TextView tv;
    Button btn;
    String[][] doctor_details ={};
    HashMap<String,String> item;
    ArrayList list;
    SimpleAdapter sa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_doctor_details);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        tv = findViewById(R.id.textViewCartTitle);
        btn = findViewById(R.id.buttonLTDBack);

        Intent it = getIntent();
        String title = it.getStringExtra("title");
        tv.setText(title);

        if(title.compareTo("Family Physician")==0){
            doctor_details = doctor_details1;
        }
        else if(title.compareTo("Dietician")==0){
            doctor_details = doctor_details2;
        }
        else if(title.compareTo("Dentist")==0){
            doctor_details = doctor_details3;
        }
        else if(title.compareTo("Surgeon")==0){
            doctor_details = doctor_details4;
        }
        else if(title.compareTo("Cardiologist")==0){
            doctor_details = doctor_details5;
        }


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(DoctorDetails.this, FindDoctor.class));
            }
        });

        list = new ArrayList();
        for(int i=0;i<doctor_details.length;i++){
            item =new HashMap<String,String>();
            item.put("line1",doctor_details[i][0]);
            item.put("line2",doctor_details[i][1]);
            item.put("line3",doctor_details[i][2]);
            item.put("line4",doctor_details[i][3]);
            item.put("line5","cons fee:"+doctor_details[i][4]+"/-Rs");
            list.add(item);
        }
        sa = new SimpleAdapter(this,list,R.layout.multil_lines,new String[]{"line1","line2","line3","line4","line5"},new int[]{R.id.line_a,R.id.line_b,R.id.line_c,R.id.line_d,R.id.line_e});
        ListView lst = findViewById(R.id.ListViewLT);
        lst.setAdapter(sa);
        lst.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Intent it = new Intent(DoctorDetails.this,BookAppointment.class);
                it.putExtra("text1",title);
                it.putExtra("text2",doctor_details[i][0]);
                it.putExtra("text3",doctor_details[i][1]);
                it.putExtra("text4",doctor_details[i][2]);
                it.putExtra("text5",doctor_details[i][3]);
                startActivity(it);

            }

        });
    }
}