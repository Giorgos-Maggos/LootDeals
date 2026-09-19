package com.lootdeals.controller;

import com.fasterxml.jackson.databind.JsonNode;
import com.lootdeals.service.AggregatorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/aggregator")
public class AggregatorController {

    private final AggregatorService aggregatorService;

    public AggregatorController(AggregatorService aggregatorService) {
        this.aggregatorService = aggregatorService;
    }

    @GetMapping("/trending")
    public JsonNode getTrending() {
        return aggregatorService.getTrendingDeals();
    }

    @GetMapping("/search")
    public JsonNode search(@RequestParam String title) {
        return aggregatorService.searchGames(title);
    }

    @GetMapping("/prices")
    public JsonNode getPrices(@RequestParam String id) {
        return aggregatorService.getGamePrices(id);
    }
}