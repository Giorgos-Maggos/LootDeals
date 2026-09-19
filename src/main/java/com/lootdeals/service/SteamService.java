package com.lootdeals.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.lootdeals.dto.SteamSearchResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Slf4j
@Service
public class SteamService {

    private static final String STORE_SEARCH_URL = "https://store.steampowered.com/api/storesearch/";
    private static final String APP_DETAILS_URL = "https://store.steampowered.com/api/appdetails";

    private final RestTemplate restTemplate;

    public SteamService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public SteamSearchResponseDTO searchGamesOnSteam(String query) {
        URI uri = UriComponentsBuilder.fromHttpUrl(STORE_SEARCH_URL)
                .queryParam("term", query)
                .queryParam("l", "english")
                .queryParam("cc", "US")
                .build()
                .toUri();

        log.debug("Calling Steam search API for query: {}", query);
        SteamSearchResponseDTO response = restTemplate.getForObject(uri, SteamSearchResponseDTO.class);

        if (response != null && response.getItems() != null) {
            for (SteamSearchResponseDTO.SteamItemDTO item : response.getItems()) {
                if (item.getPrice() == null || item.getPrice().getFinal_price() == 0) {
                    fetchDetailedPrice(item);
                }
            }
        }
        return response;
    }

    private void fetchDetailedPrice(SteamSearchResponseDTO.SteamItemDTO item) {
        try {
            URI uri = UriComponentsBuilder.fromHttpUrl(APP_DETAILS_URL)
                    .queryParam("appids", item.getId())
                    .queryParam("cc", "GR")
                    .build()
                    .toUri();

            JsonNode root = restTemplate.getForObject(uri, JsonNode.class);

            if (root != null && root.has(String.valueOf(item.getId()))) {
                JsonNode appData = root.get(String.valueOf(item.getId()));
                if (appData.has("success") && appData.get("success").asBoolean() && appData.has("data")) {
                    JsonNode data = appData.get("data");

                    if (data.has("price_overview")) {
                        JsonNode priceNode = data.get("price_overview");

                        if (item.getPrice() == null) {
                            item.setPrice(new SteamSearchResponseDTO.SteamItemDTO.PriceDTO());
                        }

                        if (priceNode.has("final")) {
                            item.getPrice().setFinal_price(priceNode.get("final").asDouble());
                        }
                        if (priceNode.has("initial")) {
                            item.getPrice().setInitial(priceNode.get("initial").asDouble());
                        }
                        if (priceNode.has("discount_percent")) {
                            item.getPrice().setDiscount_percent(priceNode.get("discount_percent").asInt());
                        }
                    }
                }
            }
        } catch (Exception e) {
            log.warn("Could not fetch price for AppID {}: {}", item.getId(), e.getMessage());
        }
    }
}