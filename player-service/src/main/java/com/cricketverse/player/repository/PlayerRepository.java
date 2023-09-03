package com.cricketverse.player.repository;

import com.cricketverse.player.model.Player;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerRepository extends JpaRepository<Player, String> {
    List<Player> findByCurrentTeamId(String teamId);
    List<Player> findByNationality(String nationality);
    List<Player> findByPlayerRole(Player.PlayerRole role);
    Page<Player> findByIsActiveTrue(Pageable pageable);

    @Query("SELECT p FROM Player p WHERE LOWER(p.fullName) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(p.displayName) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Player> searchPlayers(String query);
}
