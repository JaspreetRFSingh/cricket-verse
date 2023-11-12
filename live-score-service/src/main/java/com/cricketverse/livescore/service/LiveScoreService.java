package com.cricketverse.livescore.service;

import com.cricketverse.common.exception.ResourceNotFoundException;
import com.cricketverse.livescore.dto.*;
import com.cricketverse.livescore.model.Match;
import com.cricketverse.livescore.repository.MatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LiveScoreService {

    private final MatchRepository matchRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public List<MatchDto> getLiveMatches() {
        return matchRepository.findByStatus(Match.MatchStatus.LIVE).stream()
                .map(this::mapToDto).collect(Collectors.toList());
    }

    public MatchDto getMatchById(String id) {
        return mapToDto(matchRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Match", "id", id)));
    }

    public Page<MatchDto> getUpcomingMatches(Pageable pageable) {
        return matchRepository.findByStatusOrderByMatchDateDesc(Match.MatchStatus.UPCOMING, pageable)
                .map(this::mapToDto);
    }

    public Page<MatchDto> getCompletedMatches(Pageable pageable) {
        return matchRepository.findByStatusOrderByMatchDateDesc(Match.MatchStatus.COMPLETED, pageable)
                .map(this::mapToDto);
    }

    public Page<MatchDto> getMatchesByTeam(String teamId, Pageable pageable) {
        return matchRepository.findMatchesByTeam(teamId, pageable).map(this::mapToDto);
    }

    public void broadcastScoreUpdate(String matchId, ScoreUpdateDto update) {
        messagingTemplate.convertAndSend("/topic/match/" + matchId, update);
        messagingTemplate.convertAndSend("/topic/live-scores", update);
    }

    private MatchDto mapToDto(Match m) {
        return MatchDto.builder()
                .id(m.getId()).title(m.getTitle()).format(m.getFormat().name())
                .team1Id(m.getTeam1Id()).team1Name(m.getTeam1Name()).team1LogoUrl(m.getTeam1LogoUrl())
                .team2Id(m.getTeam2Id()).team2Name(m.getTeam2Name()).team2LogoUrl(m.getTeam2LogoUrl())
                .venue(m.getVenue()).city(m.getCity()).matchDate(m.getMatchDate())
                .status(m.getStatus().name())
                .tossWinner(m.getTossWinner()).tossDecision(m.getTossDecision())
                .team1Score(m.getTeam1Score()).team1Wickets(m.getTeam1Wickets()).team1Overs(m.getTeam1Overs())
                .team2Score(m.getTeam2Score()).team2Wickets(m.getTeam2Wickets()).team2Overs(m.getTeam2Overs())
                .currentBatsmanName(m.getCurrentBatsmanName()).currentBatsmanRuns(m.getCurrentBatsmanRuns())
                .currentBatsmanBalls(m.getCurrentBatsmanBalls())
                .currentBowlerName(m.getCurrentBowlerName()).currentBowlerFigures(m.getCurrentBowlerFigures())
                .currentRunRate(m.getCurrentRunRate()).requiredRunRate(m.getRequiredRunRate())
                .result(m.getResult()).manOfTheMatch(m.getManOfTheMatch())
                .seriesName(m.getSeriesName()).lastBallCommentary(m.getLastBallCommentary())
                .build();
    }
}
