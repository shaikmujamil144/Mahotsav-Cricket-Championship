package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.entity.Team;
import com.mahotsav.cricket.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/teams")
@CrossOrigin(origins = "*")
public class TeamController {
    
    @Autowired
    private TeamService teamService;
    
    @PostMapping
    public ResponseEntity<Team> createTeam(@Valid @RequestBody Team team) {
        try {
            Team createdTeam = teamService.createTeam(team);
            return new ResponseEntity<>(createdTeam, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST);
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Team>> getAllTeams() {
        List<Team> teams = teamService.getAllTeams();
        return new ResponseEntity<>(teams, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Team> getTeamById(@PathVariable Long id) {
        return teamService.getTeamById(id)
                .map(team -> new ResponseEntity<>(team, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    @GetMapping("/institute/{instituteName}")
    public ResponseEntity<List<Team>> getTeamsByInstitute(@PathVariable String instituteName) {
        List<Team> teams = teamService.getTeamsByInstitute(instituteName);
        return new ResponseEntity<>(teams, HttpStatus.OK);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Team> updateTeam(@PathVariable Long id, @Valid @RequestBody Team team) {
        try {
            Team updatedTeam = teamService.updateTeam(id, team);
            return new ResponseEntity<>(updatedTeam, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteTeam(@PathVariable Long id) {
        try {
            teamService.deleteTeam(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PutMapping("/{id}/pool")
    public ResponseEntity<Team> assignToPool(@PathVariable Long id, @RequestBody Map<String, Integer> request) {
        try {
            Integer poolNumber = request.get("poolNumber");
            Team team = teamService.assignToPool(id, poolNumber);
            return new ResponseEntity<>(team, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/pool/{poolNumber}")
    public ResponseEntity<List<Team>> getTeamsByPool(@PathVariable Integer poolNumber) {
        List<Team> teams = teamService.getTeamsByPool(poolNumber);
        return new ResponseEntity<>(teams, HttpStatus.OK);
    }
    
    @PutMapping("/{id}/promote")
    public ResponseEntity<Team> promoteTeam(@PathVariable Long id) {
        try {
            Team team = teamService.promoteTeam(id);
            return new ResponseEntity<>(team, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/promoted")
    public ResponseEntity<List<Team>> getPromotedTeams() {
        List<Team> teams = teamService.getPromotedTeams();
        return new ResponseEntity<>(teams, HttpStatus.OK);
    }
}
