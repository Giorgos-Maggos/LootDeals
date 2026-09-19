package com.lootdeals.controller;

import com.lootdeals.dto.DealRequestDTO;
import com.lootdeals.entity.Deal;
import com.lootdeals.service.DealService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/deals")
public class DealController {

    private final DealService dealService;

    public DealController(DealService dealService) {
        this.dealService = dealService;
    }

    @PostMapping
    public Deal createDeal(@Valid @RequestBody DealRequestDTO dealDto) {
        return dealService.createDeal(dealDto);
    }

    @GetMapping
    public List<Deal> getAllDeals() {
        return dealService.getAllDeals();
    }

    @GetMapping("/game/{gameId}")
    public List<Deal> getDealsByGameId(@PathVariable Long gameId) {
        return dealService.findByGameId(gameId);
    }
}