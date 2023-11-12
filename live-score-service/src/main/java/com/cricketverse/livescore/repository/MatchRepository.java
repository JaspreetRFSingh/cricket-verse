package com.cricketverse.livescore.repository;

import com.cricketverse.livescore.model.Match;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, String> {
    List<Match> findByStatus(Match.MatchStatus status);
    List<Match> findByStatusIn(List<Match.MatchStatus> statuses);
    Page<Match> findByStatusOrderByMatchDateDesc(Match.MatchStatus status, Pageable pageable);

    @Query("SELECT m FROM Match m WHERE m.team1Id = :teamId OR m.team2Id = :teamId ORDER BY m.matchDate DESC")
    Page<Match> findMatchesByTeam(String teamId, Pageable pageable);

    List<Match> findBySeriesNameOrderByMatchDateAsc(String seriesName);
}
