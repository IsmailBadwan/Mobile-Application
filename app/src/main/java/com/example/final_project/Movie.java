package com.example.final_project;

public class Movie {
    private String name;
    private String rate;
    private int coverImage;

    public Movie(String name, String rate, int coverImage) {
        this.name = name;
        this.rate = rate;
        this.coverImage = coverImage;
    }

    public String getName() {
        return name;
    }

    public String getRate() {
        return rate;
    }

    public int getCoverImage() {
        return coverImage;
    }
}