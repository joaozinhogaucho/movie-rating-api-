package com.movieratingapi.service;

import com.movieratingapi.client.OmdbClient;
import com.movieratingapi.dto.MovieRatingResponse;
import com.movieratingapi.dto.OmdbResponse;
import com.movieratingapi.exception.MovieNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MovieRatingService {

    private final OmdbClient omdbClient;

    public MovieRatingService(OmdbClient omdbClient) {
        this.omdbClient = omdbClient;
    }

    public MovieRatingResponse getRating(String title) {
        OmdbResponse omdbResponse = omdbClient.searchByTitle(title);

        if (omdbResponse == null || !omdbResponse.isSuccess()) {
            throw new MovieNotFoundException(title);
        }

        return new MovieRatingResponse(
                omdbResponse.title(),
                omdbResponse.year(),
                omdbResponse.imdbRating(),
                omdbResponse.imdbId(),
                omdbResponse.genre(),
                omdbResponse.plot()
        );
    }
}
