package com.mahotsav.cricket.service;

import com.mahotsav.cricket.entity.Team;
import com.mahotsav.cricket.entity.Tournament;
import com.mahotsav.cricket.entity.Tournament.TournamentStatus;
import com.mahotsav.cricket.repository.TeamRepository;
import com.mahotsav.cricket.repository.TournamentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TournamentService {
    
    private final TournamentRepository tournamentRepository;
    private final TeamRepository teamRepository;
    
    @Transactional
    public Tournament createTournament(Tournament tournament) {
        return tournamentRepository.save(tournament);
    }
    
    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }
    
    public Optional<Tournament> getTournamentById(Long id) {
        return tournamentRepository.findById(id);
    }
    
    public List<Tournament> getTournamentsByStatus(TournamentStatus status) {
        return tournamentRepository.findByStatus(status);
    }
    
    @Transactional
    public Tournament updateTournament(Long id, Tournament tournamentDetails) {
        Tournament tournament = tournamentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tournament not found"));
        
        tournament.setName(tournamentDetails.getName());
        tournament.setStartDate(tournamentDetails.getStartDate());
        tournament.setEndDate(tournamentDetails.getEndDate());
        tournament.setLocation(tournamentDetails.getLocation());
        tournament.setStatus(tournamentDetails.getStatus());
        tournament.setDescription(tournamentDetails.getDescription());
        tournament.setRules(tournamentDetails.getRules());
        tournament.setMaxTeams(tournamentDetails.getMaxTeams());
        tournament.setEntryFee(tournamentDetails.getEntryFee());
        tournament.setPrizeMoney(tournamentDetails.getPrizeMoney());
        
        return tournamentRepository.save(tournament);
    }
    
    @Transactional
    public Tournament addTeamToTournament(Long tournamentId, Long teamId) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new RuntimeException("Tournament not found"));
        
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));
        
        if (tournament.getMaxTeams() != null && 
            tournament.getParticipatingTeams().size() >= tournament.getMaxTeams()) {
            throw new RuntimeException("Tournament is full");
        }
        
        if (!tournament.getParticipatingTeams().contains(team)) {
            tournament.getParticipatingTeams().add(team);
        }
        
        return tournamentRepository.save(tournament);
    }
    
    @Transactional
    public Tournament removeTeamFromTournament(Long tournamentId, Long teamId) {
        Tournament tournament = tournamentRepository.findById(tournamentId)
                .orElseThrow(() -> new RuntimeException("Tournament not found"));
        
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));
        
        tournament.getParticipatingTeams().remove(team);
        
        return tournamentRepository.save(tournament);
    }
    
    @Transactional
    public void deleteTournament(Long id) {
        if (!tournamentRepository.existsById(id)) {
            throw new RuntimeException("Tournament not found");
        }
        tournamentRepository.deleteById(id);
    }
}
