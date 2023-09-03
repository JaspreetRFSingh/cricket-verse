package com.cricketverse.player.controller;

import com.cricketverse.common.dto.ApiResponse;
import com.cricketverse.common.dto.PagedResponse;
import com.cricketverse.player.dto.*;
import com.cricketverse.player.service.PlayerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<PlayerDto>>> getAllPlayers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<PlayerDto> players = playerService.getAllActivePlayers(PageRequest.of(page, size));
        PagedResponse<PlayerDto> response = PagedResponse.<PlayerDto>builder()
                .content(players.getContent()).pageNumber(players.getNumber())
                .pageSize(players.getSize()).totalElements(players.getTotalElements())
                .totalPages(players.getTotalPages()).last(players.isLast()).build();
        return ResponseEntity.ok(ApiResponse.success(response));
    }

    @GetMapping("/{playerId}")
    public ResponseEntity<ApiResponse<PlayerDto>> getPlayer(@PathVariable String playerId) {
        return ResponseEntity.ok(ApiResponse.success(playerService.getPlayerById(playerId)));
    }

    @GetMapping("/team/{teamId}")
    public ResponseEntity<ApiResponse<List<PlayerDto>>> getPlayersByTeam(@PathVariable String teamId) {
        return ResponseEntity.ok(ApiResponse.success(playerService.getPlayersByTeam(teamId)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<PlayerDto>>> searchPlayers(@RequestParam String q) {
        return ResponseEntity.ok(ApiResponse.success(playerService.searchPlayers(q)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PlayerDto>> createPlayer(@Valid @RequestBody CreatePlayerRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Player created", playerService.createPlayer(request)));
    }

    @GetMapping("/{playerId}/stats")
    public ResponseEntity<ApiResponse<List<PlayerStatsDto>>> getPlayerStats(@PathVariable String playerId) {
        return ResponseEntity.ok(ApiResponse.success(playerService.getPlayerStats(playerId)));
    }
}
