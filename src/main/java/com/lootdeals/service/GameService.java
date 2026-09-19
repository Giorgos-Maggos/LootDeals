package com.lootdeals.service;

import com.lootdeals.dto.AddGameRequestDTO;
import com.lootdeals.entity.Deal;
import com.lootdeals.entity.Game;
import com.lootdeals.exception.DuplicateResourceException;
import com.lootdeals.exception.ResourceNotFoundException;
import com.lootdeals.repository.GameRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Transactional(readOnly = true)
    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    @Transactional
    public Game save(Game game) {
        return gameRepository.save(game);
    }

    @Transactional(readOnly = true)
    public Optional<Game> findById(Long id) {
        return gameRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public boolean existsBySteamAppId(String steamAppId) {
        return gameRepository.existsBySteamAppId(steamAppId);
    }

    @Transactional
    public Game addGameWithDeal(AddGameRequestDTO dto) {
        if (gameRepository.existsBySteamAppId(dto.getGameID())) {
            throw new DuplicateResourceException("Game with ID " + dto.getGameID() + " already exists!");
        }

        Game game = new Game();
        game.setTitle(dto.getTitle());
        game.setImageUrl(dto.getThumb());
        game.setSteamAppId(dto.getGameID());

        Deal deal = new Deal();
        deal.setGame(game);
        deal.setCurrentPrice(dto.getSalePrice());
        deal.setOriginalPrice(dto.getNormalPrice());
        deal.setDiscountPercentage(dto.getSavings());
        deal.setStoreName(dto.getStoreName());
        deal.setDealUrl(dto.getDealUrl());

        game.getDeals().add(deal);
        return gameRepository.save(game);
    }

    @Transactional
    public void deleteById(Long id) {
        if (!gameRepository.existsById(id)) {
            throw new ResourceNotFoundException("Game not found with id: " + id);
        }
        gameRepository.deleteById(id);
    }
}