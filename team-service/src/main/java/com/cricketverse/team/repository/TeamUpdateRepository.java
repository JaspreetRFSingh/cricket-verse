package com.cricketverse.team.repository;

import com.cricketverse.team.model.TeamUpdate;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamUpdateRepository extends JpaRepository<TeamUpdate, String> {
    Page<TeamUpdate> findByTeamIdOrderByPublishedAtDesc(String teamId, Pageable pageable);
    List<TeamUpdate> findByTeamIdAndUpdateType(String teamId, TeamUpdate.UpdateType updateType);
    Page<TeamUpdate> findByUpdateTypeOrderByPublishedAtDesc(TeamUpdate.UpdateType updateType, Pageable pageable);
}
