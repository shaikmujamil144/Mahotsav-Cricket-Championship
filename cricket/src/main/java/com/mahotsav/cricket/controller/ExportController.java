package com.mahotsav.cricket.controller;

import com.mahotsav.cricket.entity.Player;
import com.mahotsav.cricket.entity.Team;
import com.mahotsav.cricket.service.ExcelExportService;
import com.mahotsav.cricket.service.PlayerService;
import com.mahotsav.cricket.service.TeamService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/export")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@Tag(name = "Export", description = "APIs for exporting data to Excel")
public class ExportController {
    
    private final ExcelExportService excelExportService;
    private final TeamService teamService;
    private final PlayerService playerService;
    
    @GetMapping("/teams")
    @Operation(summary = "Export all teams to Excel")
    public ResponseEntity<byte[]> exportTeams() {
        try {
            List<Team> teams = teamService.getAllTeams();
            byte[] excelData = excelExportService.exportTeamsToExcel(teams);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "teams.xlsx");
            
            return new ResponseEntity<>(excelData, headers, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/players")
    @Operation(summary = "Export all players to Excel")
    public ResponseEntity<byte[]> exportPlayers() {
        try {
            List<Player> players = playerService.getAllPlayers();
            byte[] excelData = excelExportService.exportPlayersToExcel(players);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "players.xlsx");
            
            return new ResponseEntity<>(excelData, headers, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/team/{teamId}/players")
    @Operation(summary = "Export players of a specific team to Excel")
    public ResponseEntity<byte[]> exportTeamPlayers(@PathVariable Long teamId) {
        try {
            List<Player> players = playerService.getPlayersByTeam(teamId);
            byte[] excelData = excelExportService.exportPlayersToExcel(players);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
            headers.setContentDispositionFormData("attachment", "team_" + teamId + "_players.xlsx");
            
            return new ResponseEntity<>(excelData, headers, HttpStatus.OK);
        } catch (IOException e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
