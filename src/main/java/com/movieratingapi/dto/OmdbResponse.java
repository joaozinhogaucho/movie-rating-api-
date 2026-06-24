package com.movieratingapi.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record OmdbResponse(
        @JsonProperty("Title") String title,
        @JsonProperty("Year") String year,
        @JsonProperty("Genre") String genre,
        @JsonProperty("Plot") String plot,
        @JsonProperty("imdbRating") String imdbRating,
        @JsonProperty("imdbID") String imdbId,
        @JsonProperty("Response") String response,
        @JsonProperty("Error") String error
) {

    public boolean isSuccess() {
        return "True".equalsIgnoreCase(response);
    }
}
