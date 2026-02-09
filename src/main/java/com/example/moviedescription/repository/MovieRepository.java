package com.example.moviedescription.repository;

import com.example.moviedescription.model.Movies;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movies, Long> {
}

