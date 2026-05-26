package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.entity.Tournament;
import com.mahotsav.cricket.entity.Tournament.TournamentStatus;
import com.mahotsav.cricket.service.TournamentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tournaments")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Tournament Management", description = "APIs for managing tournaments")
public class TournamentController {
    
    private final TournamentService tournamentService;
    
    @PostMapping
    @Operation(summary = "Create a new tournament")
    public ResponseEntity<Tournament> createTournament(@Valid @RequestBody Tournament tournament) {
        try {
            Tournament created = tournamentService.createTournament(tournament);
            return new ResponseEntity<>(created, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping
    @Operation(summary = "Get all tournaments")
    public ResponseEntity<List<Tournament>> getAllTournaments() {
        List<Tournament> tournaments = tournamentService.getAllTournaments();
        return new ResponseEntity<>(tournaments, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get tournament by ID")
    public ResponseEntity<Tournament> getTournamentById(@PathVariable Long id) {
        return tournamentService.getTournamentById(id)
                .map(tournament -> new ResponseEntity<>(tournament, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/status/{status}")
    @Operation(summary = "Get tournaments by status")
    public ResponseEntity<List<Tournament>> getTournamentsByStatus(@PathVariable TournamentStatus status) {
        List<Tournament> tournaments = tournamentService.getTournamentsByStatus(status);
        return new ResponseEntity<>(tournaments, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Update tournament")
    public ResponseEntity<Tournament> updateTournament(@PathVariable Long id, 
                                                       @Valid @RequestBody Tournament tournament) {
        try {
            Tournament updated = tournamentService.updateTournament(id, tournament);
            return new ResponseEntity<>(updated, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    
    @PostMapping("/{tournamentId}/teams/{teamId}")
    @Operation(summary = "Add team to tournament")
    public ResponseEntity<Tournament> addTeamToTournament(@PathVariable Long tournamentId, 
                                                          @PathVariable Long teamId) {
        try {
            Tournament tournament = tournamentService.addTeamToTournament(tournamentId, teamId);
            return new ResponseEntity<>(tournament, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
    
    @DeleteMapping("/{tournamentId}/teams/{teamId}")
    @Operation(summary = "Remove team from tournament")
    public ResponseEntity<Tournament> removeTeamFromTournament(@PathVariable Long tournamentId, 
                                                               @PathVariable Long teamId) {
        try {
            Tournament tournament = tournamentService.removeTeamFromTournament(tournamentId, teamId);
            return new ResponseEntity<>(tournament, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete tournament")
    public ResponseEntity<HttpStatus> deleteTournament(@PathVariable Long id) {
        try {
            tournamentService.deleteTournament(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
