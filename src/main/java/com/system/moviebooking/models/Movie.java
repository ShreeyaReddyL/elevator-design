package com.system.moviebooking.models;

import com.system.moviebooking.enums.Genre;

public class Movie {
    private String id;
    private String title;
    private String description;
    private int durationInMins;
    private String language;
    private Genre genre;

    public Movie(String id, String title, String description, int durationInMins, String language, Genre genre) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.durationInMins = durationInMins;
        this.language = language;
        this.genre = genre;
    }

    // Getters and Setters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public int getDurationInMins() { return durationInMins; }
    public String getLanguage() { return language; }
    public Genre getGenre() { return genre; }
}
