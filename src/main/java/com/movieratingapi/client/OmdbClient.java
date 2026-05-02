package com.movieratingapi.client;

import com.movieratingapi.config.OmdbProperties;
import com.movieratingapi.dto.OmdbResponse;
import com.movieratingapi.exception.OmdbApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class OmdbClient {

    private static final Logger log = LoggerFactory.getLogger(OmdbClient.class);

    private final RestClient restClient;
    private final OmdbProperties properties;

    public OmdbClient(RestClient omdbRestClient, OmdbProperties properties) {
        this.restClient = omdbRestClient;
        this.properties = properties;
    }

    public OmdbResponse searchByTitle(String title) {
        try {
            log.info("Buscando filme na OMDb API: {}", title);

            return restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .queryParam("apikey", properties.apiKey())
                            .queryParam("t", title)
                            .build())
                    .retrieve()
                    .body(OmdbResponse.class);
        } catch (RestClientException ex) {
            log.error("Erro ao comunicar com a OMDb API para o título: {}", title);
            throw new OmdbApiException("Falha na comunicação com a OMDb API", ex);
        }
    }
}
