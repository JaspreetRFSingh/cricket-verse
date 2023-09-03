package com.cricketverse.player.service;

import com.cricketverse.common.exception.ResourceNotFoundException;
import com.cricketverse.player.dto.*;
import com.cricketverse.player.model.Player;
import com.cricketverse.player.model.PlayerStats;
import com.cricketverse.player.repository.PlayerRepository;
import com.cricketverse.player.repository.PlayerStatsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerStatsRepository playerStatsRepository;

    public Page<PlayerDto> getAllActivePlayers(Pageable pageable) {
        return playerRepository.findByIsActiveTrue(pageable).map(this::mapToDto);
    }

    public PlayerDto getPlayerById(String id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Player", "id", id));
        return mapToDto(player);
    }

    public List<PlayerDto> getPlayersByTeam(String teamId) {
        return playerRepository.findByCurrentTeamId(teamId).stream()
                .map(this::mapToDto).collect(Collectors.toList());
    }

    public List<PlayerDto> searchPlayers(String query) {
        return playerRepository.searchPlayers(query).stream()
                .map(this::mapToDto).collect(Collectors.toList());
    }

    @Transactional
    public PlayerDto createPlayer(CreatePlayerRequest request) {
        Player player = Player.builder()
                .fullName(request.getFullName())
                .displayName(request.getDisplayName() != null ? request.getDisplayName() : request.getFullName())
                .profileImageUrl(request.getProfileImageUrl())
                .nationality(request.getNationality())
                .dateOfBirth(request.getDateOfBirth())
                .playerRole(Player.PlayerRole.valueOf(request.getPlayerRole()))
                .battingStyle(Player.BattingStyle.valueOf(request.getBattingStyle()))
                .bowlingStyle(request.getBowlingStyle() != null ? Player.BowlingStyle.valueOf(request.getBowlingStyle()) : null)
                .currentTeamId(request.getCurrentTeamId())
                .currentTeamName(request.getCurrentTeamName())
                .bio(request.getBio())
                .isActive(true)
                .isInternational(true)
                .build();
        return mapToDto(playerRepository.save(player));
    }

    public List<PlayerStatsDto> getPlayerStats(String playerId) {
        return playerStatsRepository.findByPlayerId(playerId).stream()
                .map(this::mapStatsToDto).collect(Collectors.toList());
    }

    private PlayerDto mapToDto(Player p) {
        return PlayerDto.builder()
                .id(p.getId()).fullName(p.getFullName()).displayName(p.getDisplayName())
                .profileImageUrl(p.getProfileImageUrl()).nationality(p.getNationality())
                .dateOfBirth(p.getDateOfBirth()).playerRole(p.getPlayerRole().name())
                .battingStyle(p.getBattingStyle().name())
                .bowlingStyle(p.getBowlingStyle() != null ? p.getBowlingStyle().name() : null)
                .currentTeamId(p.getCurrentTeamId()).currentTeamName(p.getCurrentTeamName())
                .bio(p.getBio()).active(p.isActive()).international(p.isInternational())
                .build();
    }

    private PlayerStatsDto mapStatsToDto(PlayerStats s) {
        return PlayerStatsDto.builder()
                .id(s.getId()).playerId(s.getPlayer().getId()).format(s.getFormat().name())
                .matches(s.getMatches()).innings(s.getInnings()).runs(s.getRuns())
                .battingAverage(s.getBattingAverage()).strikeRate(s.getStrikeRate())
                .hundreds(s.getHundreds()).fifties(s.getFifties()).highestScore(s.getHighestScore())
                .wickets(s.getWickets()).bowlingAverage(s.getBowlingAverage())
                .economyRate(s.getEconomyRate()).bestBowling(s.getBestBowling())
                .catches(s.getCatches()).stumpings(s.getStumpings())
                .build();
    }
}
