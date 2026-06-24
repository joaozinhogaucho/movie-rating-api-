package com.movieratingapi.service;

import com.movieratingapi.client.OmdbClient;
import com.movieratingapi.dto.MovieRatingResponse;
import com.movieratingapi.dto.OmdbResponse;
import com.movieratingapi.exception.MovieNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MovieRatingServiceTest {

    @Mock
    private OmdbClient omdbClient;

    @InjectMocks
    private MovieRatingService movieRatingService;

    @Test
    void shouldReturnRatingWhenMovieExists() {
        OmdbResponse omdbResponse = new OmdbResponse(
                "The Matrix", "1999", "Action, Sci-Fi",
                "A computer hacker learns about the true nature of reality.",
                "8.7", "tt0133093", "True", null
        );
        when(omdbClient.searchByTitle("The Matrix")).thenReturn(omdbResponse);

        MovieRatingResponse result = movieRatingService.getRating("The Matrix");

        assertThat(result.title()).isEqualTo("The Matrix");
        assertThat(result.year()).isEqualTo("1999");
        assertThat(result.imdbRating()).isEqualTo("8.7");
        assertThat(result.imdbId()).isEqualTo("tt0133093");
    }

    @Test
    void shouldThrowExceptionWhenMovieNotFound() {
        OmdbResponse omdbResponse = new OmdbResponse(
                null, null, null, null, null, null, "False", "Movie not found!"
        );
        when(omdbClient.searchByTitle("NonExistentMovie")).thenReturn(omdbResponse);

        assertThatThrownBy(() -> movieRatingService.getRating("NonExistentMovie"))
                .isInstanceOf(MovieNotFoundException.class)
                .hasMessageContaining("NonExistentMovie");
    }

    @Test
    void shouldThrowExceptionWhenResponseIsNull() {
        when(omdbClient.searchByTitle("NullMovie")).thenReturn(null);

        assertThatThrownBy(() -> movieRatingService.getRating("NullMovie"))
                .isInstanceOf(MovieNotFoundException.class);
    }
}
