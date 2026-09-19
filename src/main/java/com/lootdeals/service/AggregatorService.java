package com.lootdeals.service;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Slf4j
@Service
public class AggregatorService {

    private static final String BASE_URL = "https://api.isthereanydeal.com";

    private final RestTemplate restTemplate;

    @Value("${itad.api.key}")
    private String apiKey;

    public AggregatorService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public JsonNode searchGames(String title) {
        URI uri = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .path("/games/search/v1")
                .queryParam("key", apiKey)
                .queryParam("title", title)
                .build()
                .toUri();

        log.debug("Searching ITAD games for title: {}", title);
        return restTemplate.getForObject(uri, JsonNode.class);
    }

    public JsonNode getGamePrices(String itadGameId) {
        URI uri = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .path("/games/prices/v2")
                .queryParam("key", apiKey)
                .queryParam("nondeals", true)
                .queryParam("country", "GR")
                .build()
                .toUri();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        List<String> gameIds = List.of(itadGameId);
        HttpEntity<List<String>> request = new HttpEntity<>(gameIds, headers);

        try {
            return restTemplate.postForObject(uri, request, JsonNode.class);
        } catch (Exception e) {
            log.error("Error calling ITAD getGamePrices for game ID {}: {}", itadGameId, e.getMessage(), e);
            throw e;
        }
    }

    public JsonNode getTrendingDeals() {
        URI uri = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                .path("/deals/v2")
                .queryParam("key", apiKey)
                .queryParam("country", "GR")
                .queryParam("limit", 20)
                .build()
                .toUri();

        log.info("Fetching trending deals from ITAD");
        try {
            JsonNode response = restTemplate.getForObject(uri, JsonNode.class);
            log.info("Successfully received trending data from ITAD");
            return response;
        } catch (Exception e) {
            log.error("Error fetching trending deals from ITAD: {}", e.getMessage(), e);
            return null;
        }
    }
}