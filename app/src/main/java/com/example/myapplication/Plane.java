package com.example.myapplication;

public class Plane {
    private String name;
    private String description;
    private String category;

    public Plane(String name, String category, String description) {
        this.name = name;
        this.category = category;
        this.description = description;
    }

    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
}