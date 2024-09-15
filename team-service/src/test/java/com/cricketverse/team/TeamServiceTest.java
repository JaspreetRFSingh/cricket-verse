package com.cricketverse.team;

import com.cricketverse.common.exception.ResourceNotFoundException;
import com.cricketverse.team.dto.CreateTeamRequest;
import com.cricketverse.team.dto.TeamDto;
import com.cricketverse.team.model.Team;
import com.cricketverse.team.repository.TeamRepository;
import com.cricketverse.team.repository.TeamUpdateRepository;
import com.cricketverse.team.service.TeamService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TeamServiceTest {

    @Mock private TeamRepository teamRepository;
    @Mock private TeamUpdateRepository teamUpdateRepository;
    @InjectMocks private TeamService teamService;

    @Test
    void getTeamById_WhenExists_ReturnsTeam() {
        Team team = Team.builder()
                .id("team-1").name("India").shortName("IND")
                .teamType(Team.TeamType.NATIONAL).country("India")
                .ranking(1).wins(500).losses(200).draws(50)
                .build();
        when(teamRepository.findById("team-1")).thenReturn(Optional.of(team));

        TeamDto result = teamService.getTeamById("team-1");

        assertNotNull(result);
        assertEquals("India", result.getName());
        assertEquals("IND", result.getShortName());
        assertEquals(1, result.getRanking());
    }

    @Test
    void getTeamById_WhenNotExists_ThrowsException() {
        when(teamRepository.findById("nonexistent")).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> teamService.getTeamById("nonexistent"));
    }

    @Test
    void createTeam_Success() {
        CreateTeamRequest request = new CreateTeamRequest();
        request.setName("Mumbai Indians");
        request.setShortName("MI");
        request.setTeamType("FRANCHISE");
        request.setCountry("India");

        when(teamRepository.findByShortName("MI")).thenReturn(Optional.empty());
        when(teamRepository.save(any(Team.class))).thenAnswer(inv -> {
            Team t = inv.getArgument(0);
            t.setId("team-new");
            return t;
        });

        TeamDto result = teamService.createTeam(request);
        assertNotNull(result);
        assertEquals("Mumbai Indians", result.getName());
    }
}
