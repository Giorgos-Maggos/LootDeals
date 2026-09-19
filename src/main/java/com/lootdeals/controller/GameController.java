package com.lootdeals.controller;

import com.lootdeals.dto.AddGameRequestDTO;
import com.lootdeals.entity.Game;
import com.lootdeals.service.GameService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/games")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/add-from-aggregator")
    public ResponseEntity<Map<String, String>> addBestDeal(@Valid @RequestBody AddGameRequestDTO payload) {
        Game savedGame = gameService.addGameWithDeal(payload);
        return ResponseEntity.ok(Map.of(
                "message", "Game added with accurate deal info!",
                "gameId", String.valueOf(savedGame.getId())
        ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable Long id) {
        gameService.deleteById(id);
        return ResponseEntity.ok().build();
    }
}