package com.lootdeals.repository;

import com.lootdeals.entity.Deal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DealRepository extends JpaRepository<Deal, Long> {

    List<Deal> findByGameId(Long gameId);

    @Query("SELECT d FROM Deal d LEFT JOIN FETCH d.game")
    List<Deal> findAllWithGame();
}