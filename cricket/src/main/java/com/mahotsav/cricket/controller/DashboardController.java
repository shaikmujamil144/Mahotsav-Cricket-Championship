package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.dto.DashboardStats;
import com.mahotsav.cricket.entity.Match.MatchStatus;
import com.mahotsav.cricket.entity.Tournament.TournamentStatus;
import com.mahotsav.cricket.repository.MatchRepository;
import com.mahotsav.cricket.repository.PlayerRepository;
import com.mahotsav.cricket.repository.TeamRepository;
import com.mahotsav.cricket.repository.TournamentRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Dashboard", description = "Dashboard statistics and overview")
public class DashboardController {
    
    private final TeamRepository teamRepository;
    private final PlayerRepository playerRepository;
    private final MatchRepository matchRepository;
    private final TournamentRepository tournamentRepository;
    
    @GetMapping("/stats")
    @Operation(summary = "Get dashboard statistics")
    public ResponseEntity<DashboardStats> getDashboardStats() {
        DashboardStats stats = new DashboardStats();
        
        stats.setTotalTeams(teamRepository.count());
        stats.setTotalPlayers(playerRepository.count());
        stats.setTotalMatches(matchRepository.count());
        stats.setUpcomingMatches((long) matchRepository.findByStatus(MatchStatus.SCHEDULED).size());
        stats.setCompletedMatches((long) matchRepository.findByStatus(MatchStatus.COMPLETED).size());
        stats.setActiveTournaments((long) tournamentRepository.findByStatus(TournamentStatus.IN_PROGRESS).size());
        stats.setPromotedTeams((long) teamRepository.findByPromotedTrue().size());
        
        // Count unique pools
        Long totalPools = teamRepository.findAll().stream()
                .map(team -> team.getPoolNumber())
                .filter(poolNumber -> poolNumber != null)
                .distinct()
                .count();
        stats.setTotalPools(totalPools);
        
        return new ResponseEntity<>(stats, HttpStatus.OK);
    }
}
