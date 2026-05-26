package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.entity.PlayerStatistics;
import com.mahotsav.cricket.service.PlayerStatisticsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statistics")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Player Statistics", description = "APIs for managing player statistics")
public class PlayerStatisticsController {
    
    private final PlayerStatisticsService statisticsService;
    
    @PostMapping("/player/{playerId}")
    @Operation(summary = "Create or update player statistics")
    public ResponseEntity<PlayerStatistics> createOrUpdateStatistics(
            @PathVariable Long playerId, 
            @RequestBody PlayerStatistics statistics) {
        try {
            PlayerStatistics saved = statisticsService.createOrUpdateStatistics(playerId, statistics);
            return new ResponseEntity<>(saved, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping("/player/{playerId}")
    @Operation(summary = "Get statistics for a player")
    public ResponseEntity<PlayerStatistics> getStatisticsByPlayerId(@PathVariable Long playerId) {
        return statisticsService.getStatisticsByPlayerId(playerId)
                .map(stats -> new ResponseEntity<>(stats, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/top-batsmen")
    @Operation(summary = "Get top batsmen")
    public ResponseEntity<List<PlayerStatistics>> getTopBatsmen(
            @RequestParam(defaultValue = "10") int limit) {
        List<PlayerStatistics> topBatsmen = statisticsService.getTopBatsmen(limit);
        return new ResponseEntity<>(topBatsmen, HttpStatus.OK);
    }
    
    @GetMapping("/top-bowlers")
    @Operation(summary = "Get top bowlers")
    public ResponseEntity<List<PlayerStatistics>> getTopBowlers(
            @RequestParam(defaultValue = "10") int limit) {
        List<PlayerStatistics> topBowlers = statisticsService.getTopBowlers(limit);
        return new ResponseEntity<>(topBowlers, HttpStatus.OK);
    }
    
    @GetMapping("/top-fielders")
    @Operation(summary = "Get top fielders")
    public ResponseEntity<List<PlayerStatistics>> getTopFielders(
            @RequestParam(defaultValue = "10") int limit) {
        List<PlayerStatistics> topFielders = statisticsService.getTopFielders(limit);
        return new ResponseEntity<>(topFielders, HttpStatus.OK);
    }
    
    @DeleteMapping("/player/{playerId}")
    @Operation(summary = "Delete player statistics")
    public ResponseEntity<HttpStatus> deleteStatistics(@PathVariable Long playerId) {
        try {
            statisticsService.deleteStatistics(playerId);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
