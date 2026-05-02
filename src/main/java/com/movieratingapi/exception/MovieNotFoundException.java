package com.movieratingapi.exception;

public class MovieNotFoundException extends RuntimeException {

    public MovieNotFoundException(String title) {
        super("Filme não encontrado: " + title);
    }
}
