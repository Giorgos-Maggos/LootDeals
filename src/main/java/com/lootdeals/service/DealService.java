package com.lootdeals.service;

import com.lootdeals.dto.DealRequestDTO;
import com.lootdeals.entity.Deal;
import com.lootdeals.entity.Game;
import com.lootdeals.exception.ResourceNotFoundException;
import com.lootdeals.repository.DealRepository;
import com.lootdeals.repository.GameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DealService {

    private final DealRepository dealRepository;
    private final GameRepository gameRepository;

    public DealService(DealRepository dealRepository, GameRepository gameRepository) {
        this.dealRepository = dealRepository;
        this.gameRepository = gameRepository;
    }

    @Transactional(readOnly = true)
    public List<Deal> findByGameId(Long gameId) {
        return dealRepository.findByGameId(gameId);
    }

    @Transactional
    public Deal save(Deal deal) {
        return dealRepository.save(deal);
    }

    @Transactional(readOnly = true)
    public List<Deal> getAllDeals() {
        return dealRepository.findAllWithGame();
    }

    /**
     * Δημιουργεί ένα νέο Deal και αποθηκεύει το εξωτερικό ID του CheapShark
     * για να μπορούμε να κάνουμε αυτόματες ενημερώσεις τιμών.
     */
    @Transactional
    public Deal createDeal(DealRequestDTO dto) {
        Game game = gameRepository.findById(dto.getGameId())
                .orElseThrow(() -> new ResourceNotFoundException("Game not found with id: " + dto.getGameId()));

        Deal deal = new Deal();
        deal.setStoreName(dto.getStoreName());
        deal.setCurrentPrice(dto.getCurrentPrice());
        deal.setOriginalPrice(dto.getOriginalPrice());
        deal.setDealUrl(dto.getDealUrl());
        deal.setExternalDealId(dto.getExternalDealId());
        deal.setGame(game);

        updateDiscount(deal);

        return dealRepository.save(deal);
    }

    /**
     * Βοηθητική μέθοδος που υπολογίζει το ποσοστό έκπτωσης.
     */
    public void updateDiscount(Deal deal) {
        double original = deal.getOriginalPrice();
        double current = deal.getCurrentPrice();

        if (original > 0 && original > current) {
            int discount = (int) Math.round(((original - current) / original) * 100);
            deal.setDiscountPercentage(discount);
        } else {
            deal.setDiscountPercentage(0);
        }
    }
}