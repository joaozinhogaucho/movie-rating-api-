package com.movieratingapi.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@EnableConfigurationProperties(OmdbProperties.class)
public class RestClientConfig {

    @Bean
    public RestClient omdbRestClient(OmdbProperties properties) {
        return RestClient.builder()
                .baseUrl(properties.apiUrl())
                .build();
    }
}
