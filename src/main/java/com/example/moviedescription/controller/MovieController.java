package com.example.moviedescription.controller;

import com.example.moviedescription.model.MovieResponse;
import com.example.moviedescription.model.Movies;
import com.example.moviedescription.service.MovieService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService service;

    public MovieController(MovieService service) {

        this.service = service;
    }

    @PostMapping
    public MovieResponse addMovie(@RequestBody Movies movie) {

        return service.addMovie(movie);
    }

    @GetMapping
    public List<Movies> getMovies() {
        return service.getAllMovies();
    }
}

