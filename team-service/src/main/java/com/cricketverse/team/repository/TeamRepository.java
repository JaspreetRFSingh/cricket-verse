package com.cricketverse.team.repository;

import com.cricketverse.team.model.Team;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeamRepository extends JpaRepository<Team, String> {
    Optional<Team> findByShortName(String shortName);
    List<Team> findByTeamType(Team.TeamType teamType);
    List<Team> findByCountry(String country);
    Page<Team> findByTeamType(Team.TeamType teamType, Pageable pageable);

    @Query("SELECT t FROM Team t ORDER BY t.ranking ASC")
    List<Team> findAllOrderByRanking();

    @Query("SELECT t FROM Team t WHERE LOWER(t.name) LIKE LOWER(CONCAT('%', :query, '%')) " +
           "OR LOWER(t.shortName) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Team> searchTeams(String query);
}
