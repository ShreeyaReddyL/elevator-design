package com.system.moviebooking.services;

import com.system.moviebooking.models.*;
import java.util.*;
import java.util.stream.Collectors;

public class SearchService {
    private List<Show> activeShows = new ArrayList<>();

    public void addShow(Show show) {
        activeShows.add(show);
    }

    public List<Movie> searchMoviesByCity(String city) {
        return activeShows.stream()
                .filter(show -> show.getHall().getId().contains(city)) // Assuming theater id or something has city, simplistic for demo
                .map(Show.class::cast) // Or some actual filtering logic
                .map(Show::getMovie)
                .distinct()
                .collect(Collectors.toList());
    }

    public List<Show> searchShows(String movieTitle, String city) {
        return activeShows.stream()
                .filter(show -> show.getMovie().getTitle().equalsIgnoreCase(movieTitle))
                .collect(Collectors.toList());
    }
}
