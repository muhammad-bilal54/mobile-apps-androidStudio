package com.example.androidproject;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class menu1 extends AppCompatActivity {

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_menu1);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView imageView = findViewById(R.id.imageView4);
        imageView.setOnClickListener(this::showPopupMenu);
    }

    private void showPopupMenu(View view) {
        PopupMenu popupMenu = new PopupMenu(this, view);
        popupMenu.getMenuInflater().inflate(R.menu.popup_menu, popupMenu.getMenu());
        //popupMenu.setOnMenuItemClickListener(this::onMenuItemClick);
        popupMenu.show();
    }


    public void appo(View view) {
        Intent intent = new Intent(this, appio.class);
        startActivity(intent);

    }

    public void profil(View view) {
        Intent intent = new Intent(this, profile.class);
        startActivity(intent);

    }
    public void doct(View view) {
        Intent intent = new Intent(this, CustomListView.class);
        startActivity(intent);
}
    public void war(View view) {
        Intent intent = new Intent(this, ward.class);
        startActivity(intent);

    }
    public void pha(View view) {
        Intent intent = new Intent(this, phar.class);
        startActivity(intent);

    }
    public void lab(View view) {
        Intent intent = new Intent(this, lab.class);
        startActivity(intent);
    }
    public void exit(View view) {
        Intent intent = new Intent(this, exit.class);
        startActivity(intent);

    }


}
