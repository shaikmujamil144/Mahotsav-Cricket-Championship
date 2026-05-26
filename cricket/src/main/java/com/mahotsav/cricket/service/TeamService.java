package com.mahotsav.cricket.service;

import com.mahotsav.cricket.entity.Team;
import com.mahotsav.cricket.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TeamService {
    
    @Autowired
    private TeamRepository teamRepository;
    
    public Team createTeam(Team team) {
        if (teamRepository.existsByTeamName(team.getTeamName())) {
            throw new RuntimeException("Team with name '" + team.getTeamName() + "' already exists");
        }
        return teamRepository.save(team);
    }
    
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }
    
    public Optional<Team> getTeamById(Long id) {
        return teamRepository.findById(id);
    }
    
    public List<Team> getTeamsByInstitute(String instituteName) {
        return teamRepository.findByInstituteName(instituteName);
    }
    
    public Team updateTeam(Long id, Team teamDetails) {
        Team team = teamRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + id));
        
        team.setTeamName(teamDetails.getTeamName());
        team.setInstituteName(teamDetails.getInstituteName());
        team.setCaptain(teamDetails.getCaptain());
        team.setViceCaptain(teamDetails.getViceCaptain());
        
        return teamRepository.save(team);
    }
    
    public void deleteTeam(Long id) {
        if (!teamRepository.existsById(id)) {
            throw new RuntimeException("Team not found with id: " + id);
        }
        teamRepository.deleteById(id);
    }
    
    public Team assignToPool(Long teamId, Integer poolNumber) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + teamId));
        team.setPoolNumber(poolNumber);
        return teamRepository.save(team);
    }
    
    public List<Team> getTeamsByPool(Integer poolNumber) {
        return teamRepository.findByPoolNumber(poolNumber);
    }
    
    public Team promoteTeam(Long teamId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + teamId));
        team.setPromoted(true);
        return teamRepository.save(team);
    }
    
    public List<Team> getPromotedTeams() {
        return teamRepository.findByPromotedTrue();
    }
}
