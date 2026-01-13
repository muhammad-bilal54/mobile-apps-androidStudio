package com.example.myfirstapp;

public class MenuCategory {
    private String name;
    private int image;

    public MenuCategory(String name, int image) {
        this.name = name;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public int getImage() {
        return image;
    }
}