package com.cricketverse.team.service;

import com.cricketverse.common.exception.DuplicateResourceException;
import com.cricketverse.common.exception.ResourceNotFoundException;
import com.cricketverse.team.dto.*;
import com.cricketverse.team.model.Team;
import com.cricketverse.team.model.TeamUpdate;
import com.cricketverse.team.repository.TeamRepository;
import com.cricketverse.team.repository.TeamUpdateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;
    private final TeamUpdateRepository teamUpdateRepository;

    public List<TeamDto> getAllTeams() {
        return teamRepository.findAll().stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public TeamDto getTeamById(String id) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "id", id));
        return mapToDto(team);
    }

    public List<TeamDto> getTeamsByType(String type) {
        Team.TeamType teamType = Team.TeamType.valueOf(type.toUpperCase());
        return teamRepository.findByTeamType(teamType).stream()
                .map(this::mapToDto).collect(Collectors.toList());
    }

    public List<TeamDto> searchTeams(String query) {
        return teamRepository.searchTeams(query).stream()
                .map(this::mapToDto).collect(Collectors.toList());
    }

    @Transactional
    public TeamDto createTeam(CreateTeamRequest request) {
        if (teamRepository.findByShortName(request.getShortName()).isPresent()) {
            throw new DuplicateResourceException("Team with short name already exists");
        }
        Team team = Team.builder()
                .name(request.getName())
                .shortName(request.getShortName())
                .logoUrl(request.getLogoUrl())
                .bannerUrl(request.getBannerUrl())
                .teamType(Team.TeamType.valueOf(request.getTeamType().toUpperCase()))
                .franchise(request.getFranchise())
                .homeGround(request.getHomeGround())
                .coach(request.getCoach())
                .captain(request.getCaptain())
                .country(request.getCountry())
                .description(request.getDescription())
                .build();
        return mapToDto(teamRepository.save(team));
    }

    public Page<TeamUpdateDto> getTeamUpdates(String teamId, Pageable pageable) {
        return teamUpdateRepository.findByTeamIdOrderByPublishedAtDesc(teamId, pageable)
                .map(this::mapUpdateToDto);
    }

    @Transactional
    public TeamUpdateDto createTeamUpdate(String teamId, CreateTeamUpdateRequest request) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException("Team", "id", teamId));

        TeamUpdate update = TeamUpdate.builder()
                .team(team)
                .title(request.getTitle())
                .content(request.getContent())
                .updateType(TeamUpdate.UpdateType.valueOf(request.getUpdateType().toUpperCase()))
                .relatedPlayerId(request.getRelatedPlayerId())
                .relatedPlayerName(request.getRelatedPlayerName())
                .sourceUrl(request.getSourceUrl())
                .build();
        return mapUpdateToDto(teamUpdateRepository.save(update));
    }

    private TeamDto mapToDto(Team team) {
        return TeamDto.builder()
                .id(team.getId()).name(team.getName()).shortName(team.getShortName())
                .logoUrl(team.getLogoUrl()).bannerUrl(team.getBannerUrl())
                .teamType(team.getTeamType().name()).franchise(team.getFranchise())
                .homeGround(team.getHomeGround()).coach(team.getCoach())
                .captain(team.getCaptain()).country(team.getCountry())
                .description(team.getDescription()).ranking(team.getRanking())
                .totalMatches(team.getTotalMatches()).wins(team.getWins())
                .losses(team.getLosses()).draws(team.getDraws())
                .build();
    }

    private TeamUpdateDto mapUpdateToDto(TeamUpdate update) {
        return TeamUpdateDto.builder()
                .id(update.getId()).teamId(update.getTeam().getId())
                .teamName(update.getTeam().getName()).title(update.getTitle())
                .content(update.getContent()).updateType(update.getUpdateType().name())
                .relatedPlayerId(update.getRelatedPlayerId())
                .relatedPlayerName(update.getRelatedPlayerName())
                .sourceUrl(update.getSourceUrl()).publishedAt(update.getPublishedAt())
                .build();
    }
}
