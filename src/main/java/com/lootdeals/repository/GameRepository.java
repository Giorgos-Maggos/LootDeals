package com.lootdeals.repository;

import com.lootdeals.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GameRepository extends JpaRepository<Game, Long> {
    // Μέθοδος για να ελέγχουμε αν ένα παιχνίδι υπάρχει ήδη
    boolean existsBySteamAppId(String steamAppId);
}