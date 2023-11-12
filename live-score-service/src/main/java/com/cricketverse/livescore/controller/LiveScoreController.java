package com.cricketverse.livescore.controller;

import com.cricketverse.common.dto.ApiResponse;
import com.cricketverse.livescore.dto.MatchDto;
import com.cricketverse.livescore.dto.ScoreUpdateDto;
import com.cricketverse.livescore.service.LiveScoreService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/live-scores")
@RequiredArgsConstructor
public class LiveScoreController {

    private final LiveScoreService liveScoreService;

    @GetMapping("/public/live")
    public ResponseEntity<ApiResponse<List<MatchDto>>> getLiveMatches() {
        return ResponseEntity.ok(ApiResponse.success(liveScoreService.getLiveMatches()));
    }

    @GetMapping("/public/match/{matchId}")
    public ResponseEntity<ApiResponse<MatchDto>> getMatch(@PathVariable String matchId) {
        return ResponseEntity.ok(ApiResponse.success(liveScoreService.getMatchById(matchId)));
    }

    @GetMapping("/upcoming")
    public ResponseEntity<ApiResponse<?>> getUpcomingMatches(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(liveScoreService.getUpcomingMatches(PageRequest.of(page, size))));
    }

    @GetMapping("/completed")
    public ResponseEntity<ApiResponse<?>> getCompletedMatches(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(liveScoreService.getCompletedMatches(PageRequest.of(page, size))));
    }

    @GetMapping("/team/{teamId}")
    public ResponseEntity<ApiResponse<?>> getMatchesByTeam(
            @PathVariable String teamId,
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ApiResponse.success(liveScoreService.getMatchesByTeam(teamId, PageRequest.of(page, size))));
    }

    @MessageMapping("/match/{matchId}/score")
    public void handleScoreUpdate(@DestinationVariable String matchId, ScoreUpdateDto update) {
        liveScoreService.broadcastScoreUpdate(matchId, update);
    }
}
