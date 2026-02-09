package com.example.moviedescription.service;

import com.example.moviedescription.model.MovieResponse;
import com.example.moviedescription.model.Movies;
import com.example.moviedescription.repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository repository;
    private final GeminiClient geminiClient;

    public MovieService(MovieRepository repository, GeminiClient geminiClient) {
        this.repository = repository;
        this.geminiClient = geminiClient;
    }

    public MovieResponse addMovie(Movies movie) {

        // Validation
        if (movie.getTitle() == null || movie.getTitle().isBlank()) {
            throw new IllegalArgumentException("Movie title is required");
        }

        // Build AI prompt
        StringBuilder prompt = new StringBuilder();
        prompt.append("Generate a movie description under 2000 characters for the title ");
        prompt.append(movie.getTitle());

        // Check if release year exists
        if (movie.getReleaseYear() != null) {
            prompt.append(" released in ");
            prompt.append(movie.getReleaseYear());
        }

        // Call Gemini
        String description = geminiClient.generateContent(prompt.toString());

        // Save description in entity
        movie.setDescription(description);
        Movies savedMovie = repository.save(movie);

        // Return MovieResponse DTO
        return new MovieResponse(
                savedMovie.getTitle(),
                savedMovie.getReleaseYear(),
                savedMovie.getDescription()
        );
    }

    public List<Movies> getAllMovies() {
        return repository.findAll();
    }
}
