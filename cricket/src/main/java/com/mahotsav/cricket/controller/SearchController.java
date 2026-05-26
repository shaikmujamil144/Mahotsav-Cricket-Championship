package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.entity.Player;
import com.mahotsav.cricket.entity.Team;
import com.mahotsav.cricket.repository.PlayerRepository;
import com.mahotsav.cricket.repository.TeamRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Search", description = "APIs for searching and filtering data")
public class SearchController {
    
    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;
    
    @GetMapping("/players/name/{name}")
    @Operation(summary = "Search players by name")
    public ResponseEntity<List<Player>> searchPlayersByName(@PathVariable String name) {
        List<Player> players = playerRepository.findByNameContainingIgnoreCase(name);
        return new ResponseEntity<>(players, HttpStatus.OK);
    }
    
    @GetMapping("/players/branch/{branch}")
    @Operation(summary = "Search players by branch")
    public ResponseEntity<List<Player>> searchPlayersByBranch(@PathVariable String branch) {
        List<Player> players = playerRepository.findByBranch(branch);
        return new ResponseEntity<>(players, HttpStatus.OK);
    }
    
    @GetMapping("/players/year/{year}")
    @Operation(summary = "Search players by year")
    public ResponseEntity<List<Player>> searchPlayersByYear(@PathVariable Integer year) {
        List<Player> players = playerRepository.findByYear(year);
        return new ResponseEntity<>(players, HttpStatus.OK);
    }
    
    @GetMapping("/players/registration/{regNumber}")
    @Operation(summary = "Find player by registration number")
    public ResponseEntity<Player> findPlayerByRegistration(@PathVariable String regNumber) {
        return playerRepository.findByRegistrationNumber(regNumber)
                .map(player -> new ResponseEntity<>(player, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/teams/name/{name}")
    @Operation(summary = "Search teams by name")
    public ResponseEntity<List<Team>> searchTeamsByName(@PathVariable String name) {
        List<Team> teams = teamRepository.findByTeamNameContainingIgnoreCase(name);
        return new ResponseEntity<>(teams, HttpStatus.OK);
    }
}
