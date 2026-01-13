package com.example.myfirstapp;

public class MenuItem {
    private String name;
    private String description;
    private double price;
    private int image;
    private float rating;

    public MenuItem(String name, String description, double price, int image, float rating) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.image = image;
        this.rating = rating;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getImage() {
        return image;
    }

    public float getRating() {
        return rating;
    }
}