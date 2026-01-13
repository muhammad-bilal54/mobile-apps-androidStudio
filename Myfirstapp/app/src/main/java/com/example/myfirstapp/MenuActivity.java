package com.example.myfirstapp;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MenuActivity extends AppCompatActivity implements MenuCategoryAdapter.OnItemClickListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        RecyclerView recyclerView = findViewById(R.id.menu_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<MenuCategory> menuCategories = new ArrayList<>();
        menuCategories.add(new MenuCategory("Starters", R.drawable.starters));
        menuCategories.add(new MenuCategory("Main Course", R.drawable.main_course));
        menuCategories.add(new MenuCategory("Drinks", R.drawable.drinks));
        menuCategories.add(new MenuCategory("Desserts", R.drawable.desserts));

        MenuCategoryAdapter adapter = new MenuCategoryAdapter(menuCategories, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onItemClick(MenuCategory category) {
        Intent intent = new Intent(this, MenuItemsActivity.class);
        intent.putExtra(MenuItemsActivity.EXTRA_CATEGORY_NAME, category.getName());
        startActivity(intent);
    }
}