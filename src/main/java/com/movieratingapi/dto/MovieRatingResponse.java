package com.movieratingapi.dto;

public record MovieRatingResponse(
        String title,
        String year,
        String imdbRating,
        String imdbId,
        String genre,
        String plot
) {
}
