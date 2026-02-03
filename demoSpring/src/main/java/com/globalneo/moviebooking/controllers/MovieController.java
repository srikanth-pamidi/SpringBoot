package com.globalneo.moviebooking.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
	@RequestMapping("/movies")
public class MovieController {

    @GetMapping
    public String getAllMovies() {
        return "List of movies";
    }

    @GetMapping("/{movieId}")
    public String getMovieDetails() {
        return "Movie details";
    }
}

