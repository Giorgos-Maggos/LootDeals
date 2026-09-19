package com.lootdeals.repository;

import com.lootdeals.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    // Check if a game already exists by its Steam App ID
    boolean existsBySteamAppId(String steamAppId);
}