package com.cricketverse.player.repository;

import com.cricketverse.player.model.PlayerStats;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerStatsRepository extends JpaRepository<PlayerStats, String> {
    List<PlayerStats> findByPlayerId(String playerId);
    PlayerStats findByPlayerIdAndFormat(String playerId, PlayerStats.MatchFormat format);
}
