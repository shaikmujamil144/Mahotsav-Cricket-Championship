package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.entity.Match;
import com.mahotsav.cricket.entity.Match.MatchStatus;
import com.mahotsav.cricket.service.MatchService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/matches")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Match Management", description = "APIs for managing cricket matches")
public class MatchController {
    
    private final MatchService matchService;
    
    @PostMapping
    @Operation(summary = "Create a new match")
    public ResponseEntity<Match> createMatch(@RequestBody Match match) {
        try {
            Match createdMatch = matchService.createMatch(match);
            return new ResponseEntity<>(createdMatch, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping
    @Operation(summary = "Get all matches")
    public ResponseEntity<List<Match>> getAllMatches() {
        List<Match> matches = matchService.getAllMatches();
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get match by ID")
    public ResponseEntity<Match> getMatchById(@PathVariable Long id) {
        return matchService.getMatchById(id)
                .map(match -> new ResponseEntity<>(match, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/team/{teamId}")
    @Operation(summary = "Get matches by team")
    public ResponseEntity<List<Match>> getMatchesByTeam(@PathVariable Long teamId) {
        List<Match> matches = matchService.getMatchesByTeam(teamId);
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }
    
    @GetMapping("/status/{status}")
    @Operation(summary = "Get matches by status")
    public ResponseEntity<List<Match>> getMatchesByStatus(@PathVariable MatchStatus status) {
        List<Match> matches = matchService.getMatchesByStatus(status);
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }
    
    @GetMapping("/pool/{poolNumber}")
    @Operation(summary = "Get matches by pool number")
    public ResponseEntity<List<Match>> getMatchesByPool(@PathVariable Integer poolNumber) {
        List<Match> matches = matchService.getMatchesByPool(poolNumber);
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }
    
    @GetMapping("/upcoming")
    @Operation(summary = "Get upcoming matches")
    public ResponseEntity<List<Match>> getUpcomingMatches() {
        List<Match> matches = matchService.getUpcomingMatches();
        return new ResponseEntity<>(matches, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update match details")
    public ResponseEntity<Match> updateMatch(@PathVariable Long id, @RequestBody Match match) {
        try {
            Match updatedMatch = matchService.updateMatch(id, match);
            return new ResponseEntity<>(updatedMatch, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}/score")
    @Operation(summary = "Update match score")
    public ResponseEntity<Match> updateMatchScore(@PathVariable Long id, 
                                                   @RequestBody Map<String, Object> scoreData) {
        try {
            Match updatedMatch = matchService.updateMatchScore(
                id,
                (Integer) scoreData.get("team1Score"),
                (Integer) scoreData.get("team1Wickets"),
                (Double) scoreData.get("team1Overs"),
                (Integer) scoreData.get("team2Score"),
                (Integer) scoreData.get("team2Wickets"),
                (Double) scoreData.get("team2Overs")
            );
            return new ResponseEntity<>(updatedMatch, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{matchId}/winner/{winnerId}")
    @Operation(summary = "Declare match winner")
    public ResponseEntity<Match> declareWinner(@PathVariable Long matchId, @PathVariable Long winnerId) {
        try {
            Match match = matchService.declareWinner(matchId, winnerId);
            return new ResponseEntity<>(match, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a match")
    public ResponseEntity<HttpStatus> deleteMatch(@PathVariable Long id) {
        try {
            matchService.deleteMatch(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
