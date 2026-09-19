package com.lootdeals.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.lootdeals.entity.Deal;
import com.lootdeals.entity.Game;
import com.lootdeals.repository.DealRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class PriceUpdateService {

    private final DealRepository dealRepository;
    private final AggregatorService aggregatorService;

    public PriceUpdateService(DealRepository dealRepository, AggregatorService aggregatorService) {
        this.dealRepository = dealRepository;
        this.aggregatorService = aggregatorService;
    }

    @Scheduled(cron = "0 0 */6 * * *") // Τρέχει κάθε 6 ώρες
    @Transactional
    public void updatePricesInBackground() {
        log.info("Starting automatic price update task");

        List<Deal> deals = dealRepository.findAll();

        for (Deal deal : deals) {
            Game game = deal.getGame();
            if (game == null || game.getSteamAppId() == null) {
                continue;
            }

            try {
                String gameIdStr = game.getSteamAppId();
                JsonNode itadData = aggregatorService.getGamePrices(gameIdStr);

                if (itadData != null && itadData.isArray() && !itadData.isEmpty()) {
                    JsonNode firstItem = itadData.get(0);
                    if (firstItem != null && firstItem.has("deals")) {
                        JsonNode shopDeals = firstItem.get("deals");

                        if (shopDeals != null && shopDeals.isArray() && !shopDeals.isEmpty()) {
                            JsonNode bestDeal = shopDeals.get(0);

                            if (bestDeal != null && bestDeal.has("price") && bestDeal.has("regular") && bestDeal.has("shop")) {
                                double salePrice = bestDeal.get("price").has("amount") ? bestDeal.get("price").get("amount").asDouble() : 0.0;
                                double normalPrice = bestDeal.get("regular").has("amount") ? bestDeal.get("regular").get("amount").asDouble() : 0.0;
                                int cut = bestDeal.has("cut") ? bestDeal.get("cut").asInt() : 0;
                                String storeName = bestDeal.get("shop").has("name") ? bestDeal.get("shop").get("name").asText() : "Unknown";
                                String dealUrl = bestDeal.has("url") ? bestDeal.get("url").asText() : "";

                                deal.setCurrentPrice(salePrice);
                                deal.setOriginalPrice(normalPrice);
                                deal.setDiscountPercentage(cut);
                                deal.setStoreName(storeName);
                                deal.setDealUrl(dealUrl);

                                dealRepository.save(deal);
                                log.info("Updated deal for '{}' - New price: {}€", game.getTitle(), salePrice);
                            }
                        }
                    }
                }

                Thread.sleep(1000);

            } catch (InterruptedException e) {
                log.warn("Price update task was interrupted");
                Thread.currentThread().interrupt();
                break;
            } catch (Exception e) {
                String title = (deal.getGame() != null) ? deal.getGame().getTitle() : ("Deal #" + deal.getId());
                log.error("Error during price update for '{}': {}", title, e.getMessage(), e);
            }
        }
        log.info("Automatic price update task completed");
    }
}