package com.cricketverse.team.controller;

import com.cricketverse.common.dto.ApiResponse;
import com.cricketverse.common.dto.PagedResponse;
import com.cricketverse.team.dto.*;
import com.cricketverse.team.service.TeamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @GetMapping("/public")
    public ResponseEntity<ApiResponse<List<TeamDto>>> getAllTeams() {
        return ResponseEntity.ok(ApiResponse.success(teamService.getAllTeams()));
    }

    @GetMapping("/{teamId}")
    public ResponseEntity<ApiResponse<TeamDto>> getTeam(@PathVariable String teamId) {
        return ResponseEntity.ok(ApiResponse.success(teamService.getTeamById(teamId)));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<ApiResponse<List<TeamDto>>> getTeamsByType(@PathVariable String type) {
        return ResponseEntity.ok(ApiResponse.success(teamService.getTeamsByType(type)));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<TeamDto>>> searchTeams(@RequestParam String q) {
        return ResponseEntity.ok(ApiResponse.success(teamService.searchTeams(q)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TeamDto>> createTeam(@Valid @RequestBody CreateTeamRequest request) {
        TeamDto team = teamService.createTeam(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Team created", team));
    }

    @GetMapping("/{teamId}/updates")
    public ResponseEntity<ApiResponse<PagedResponse<TeamUpdateDto>>> getTeamUpdates(
            @PathVariable String teamId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<TeamUpdateDto> updates = teamService.getTeamUpdates(teamId,
                PageRequest.of(page, size, Sort.by("publishedAt").descending()));
        PagedResponse<TeamUpdateDto> pagedResponse = PagedResponse.<TeamUpdateDto>builder()
                .content(updates.getContent())
                .pageNumber(updates.getNumber())
                .pageSize(updates.getSize())
                .totalElements(updates.getTotalElements())
                .totalPages(updates.getTotalPages())
                .last(updates.isLast())
                .build();
        return ResponseEntity.ok(ApiResponse.success(pagedResponse));
    }

    @PostMapping("/{teamId}/updates")
    public ResponseEntity<ApiResponse<TeamUpdateDto>> createTeamUpdate(
            @PathVariable String teamId,
            @Valid @RequestBody CreateTeamUpdateRequest request) {
        TeamUpdateDto update = teamService.createTeamUpdate(teamId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Update created", update));
    }
}
