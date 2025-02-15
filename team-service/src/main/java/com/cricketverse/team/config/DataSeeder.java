package com.cricketverse.team.config;

import com.cricketverse.team.model.Team;
import com.cricketverse.team.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("dev")
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final TeamRepository teamRepository;

    @Override
    public void run(String... args) {
        if (teamRepository.count() > 0) return;

        List<Team> teams = List.of(
            Team.builder().name("India").shortName("IND").teamType(Team.TeamType.NATIONAL)
                .country("India").ranking(1).coach("Gautam Gambhir").captain("Rohit Sharma")
                .homeGround("Various").wins(550).losses(200).draws(60).totalMatches(810).build(),
            Team.builder().name("Australia").shortName("AUS").teamType(Team.TeamType.NATIONAL)
                .country("Australia").ranking(2).coach("Andrew McDonald").captain("Pat Cummins")
                .homeGround("Various").wins(600).losses(250).draws(80).totalMatches(930).build(),
            Team.builder().name("Mumbai Indians").shortName("MI").teamType(Team.TeamType.FRANCHISE)
                .country("India").franchise("Reliance Industries").ranking(1)
                .homeGround("Wankhede Stadium").wins(130).losses(95).totalMatches(225).build(),
            Team.builder().name("Chennai Super Kings").shortName("CSK").teamType(Team.TeamType.FRANCHISE)
                .country("India").franchise("India Cements").ranking(2).captain("Ruturaj Gaikwad")
                .homeGround("MA Chidambaram Stadium").wins(128).losses(90).totalMatches(218).build(),
            Team.builder().name("England").shortName("ENG").teamType(Team.TeamType.NATIONAL)
                .country("England").ranking(3).coach("Brendon McCullum").captain("Ben Stokes")
                .homeGround("Various").wins(400).losses(300).draws(100).totalMatches(800).build()
        );
        teamRepository.saveAll(teams);
        log.info("Seeded {} teams for development", teams.size());
    }
}
