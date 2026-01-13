package com.example.myfirstapp;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MenuItemsActivity extends AppCompatActivity {

    public static final String EXTRA_CATEGORY_NAME = "EXTRA_CATEGORY_NAME";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_items);

        String categoryName = getIntent().getStringExtra(EXTRA_CATEGORY_NAME);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle(categoryName);
        }

        RecyclerView recyclerView = findViewById(R.id.menu_items_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<MenuItem> menuItems = new ArrayList<>();
        // In a real app, you would fetch this data from a database or API based on the category
        if ("Starters".equals(categoryName)) {
            menuItems.add(new MenuItem("Bruschetta", "Toasted bread with tomatoes, garlic, and basil", 5.99, R.drawable.pizza));
            menuItems.add(new MenuItem("Garlic Bread", "Buttery garlic bread", 4.99, R.drawable.burger));
        } else {
            menuItems.add(new MenuItem("Pizza", "Delicious cheese pizza", 12.99, R.drawable.pizza));
            menuItems.add(new MenuItem("Burger", "Juicy beef burger", 9.99, R.drawable.burger));
        }

        MenuItemAdapter adapter = new MenuItemAdapter(menuItems);
        recyclerView.setAdapter(adapter);
    }
}