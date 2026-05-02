package com.movieratingapi.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "omdb")
public record OmdbProperties(
        String apiUrl,
        String apiKey
) {
}
