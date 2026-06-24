package com.movieratingapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.movieratingapi.dto.MovieRatingRequest;
import com.movieratingapi.dto.MovieRatingResponse;
import com.movieratingapi.exception.GlobalExceptionHandler;
import com.movieratingapi.exception.MovieNotFoundException;
import com.movieratingapi.service.MovieRatingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(MovieRatingController.class)
@Import(GlobalExceptionHandler.class)
class MovieRatingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private MovieRatingService movieRatingService;

    @Test
    void shouldReturnMovieRating() throws Exception {
        MovieRatingResponse response = new MovieRatingResponse(
                "Inception", "2010", "8.8", "tt1375666", "Action, Sci-Fi", "A mind-bending thriller."
        );
        when(movieRatingService.getRating("Inception")).thenReturn(response);

        mockMvc.perform(post("/api/movies/rating")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new MovieRatingRequest("Inception"))))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Inception"))
                .andExpect(jsonPath("$.imdbRating").value("8.8"));
    }

    @Test
    void shouldReturn404WhenMovieNotFound() throws Exception {
        when(movieRatingService.getRating("Unknown")).thenThrow(new MovieNotFoundException("Unknown"));

        mockMvc.perform(post("/api/movies/rating")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new MovieRatingRequest("Unknown"))))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").value("Filme não encontrado: Unknown"));
    }

    @Test
    void shouldReturn400WhenTitleIsBlank() throws Exception {
        mockMvc.perform(post("/api/movies/rating")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(new MovieRatingRequest(""))))
                .andExpect(status().isBadRequest());
    }
}
