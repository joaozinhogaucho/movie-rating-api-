package com.movieratingapi.dto;

import jakarta.validation.constraints.NotBlank;

public record MovieRatingRequest(
        @NotBlank(message = "O nome do filme é obrigatório")
        String title
) {
}
