package com.lootdeals.controller;

import com.lootdeals.dto.SteamSearchResponseDTO;
import com.lootdeals.service.SteamService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/steam")
public class SteamController {

    private final SteamService steamService;

    public SteamController(SteamService steamService) {
        this.steamService = steamService;
    }

    @GetMapping("/search")
    public SteamSearchResponseDTO searchGames(@RequestParam String q) {
        return steamService.searchGamesOnSteam(q);
    }
}