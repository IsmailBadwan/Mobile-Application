package com.example.final_project;

public class Actor {
    private String name;
    private int photo;

    public Actor(String name, int photo) {
        this.name = name;
        this.photo = photo;
    }

    public String getName() {
        return name;
    }

    public int getPhoto() {
        return photo;
    }
}