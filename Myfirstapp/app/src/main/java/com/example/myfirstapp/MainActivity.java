package com.example.myfirstapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        ImageView heroImage = findViewById(R.id.hero_image);
        Glide.with(this).load(R.drawable.hero_image).into(heroImage);

        Button viewMenuButton = findViewById(R.id.view_menu_button);
        viewMenuButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MenuActivity.class);
            startActivity(intent);
        });

        RecyclerView popularItemsRecyclerView = findViewById(R.id.popular_items_recycler_view);
        popularItemsRecyclerView.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));

        List<MenuItem> popularItems = new ArrayList<>();
        popularItems.add(new MenuItem("Pizza", "Delicious cheese pizza", 12.99, R.drawable.pizza, 4.5f));
        popularItems.add(new MenuItem("Burger", "Juicy beef burger", 9.99, R.drawable.burger, 4.8f));
        popularItems.add(new MenuItem("Bruschetta", "Toasted bread with tomatoes, garlic, and basil", 5.99, R.drawable.starters, 4.2f));


        PopularItemsAdapter popularItemsAdapter = new PopularItemsAdapter(popularItems);
        popularItemsRecyclerView.setAdapter(popularItemsAdapter);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                // You are already on the home screen
                return true;
            } else if (itemId == R.id.nav_menu) {
                Intent intent = new Intent(MainActivity.this, MenuActivity.class);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_cart) {
                // Handle cart navigation
                return true;
            } else if (itemId == R.id.nav_profile) {
                // Handle profile navigation
                return true;
            }
            return false;
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.toolbar_menu, menu);
        return true;
    }
}