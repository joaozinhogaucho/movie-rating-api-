package com.movieratingapi.controller;

import com.movieratingapi.dto.MovieRatingRequest;
import com.movieratingapi.dto.MovieRatingResponse;
import com.movieratingapi.service.MovieRatingService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/movies")
public class MovieRatingController {

    private final MovieRatingService movieRatingService;

    public MovieRatingController(MovieRatingService movieRatingService) {
        this.movieRatingService = movieRatingService;
    }

    @PostMapping("/rating")
    public ResponseEntity<MovieRatingResponse> getRating(@Valid @RequestBody MovieRatingRequest request) {
        MovieRatingResponse response = movieRatingService.getRating(request.title());
        return ResponseEntity.ok(response);
    }
}
