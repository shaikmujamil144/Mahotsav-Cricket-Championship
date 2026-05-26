package com.mahotsav.cricket.service;

import com.mahotsav.cricket.entity.Match;
import com.mahotsav.cricket.entity.Match.MatchStatus;
import com.mahotsav.cricket.entity.Team;
import com.mahotsav.cricket.repository.MatchRepository;
import com.mahotsav.cricket.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MatchService {
    
    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;
    
    @Transactional
    public Match createMatch(Match match) {
        match.setCreatedAt(LocalDateTime.now());
        match.setUpdatedAt(LocalDateTime.now());
        return matchRepository.save(match);
    }
    
    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }
    
    public Optional<Match> getMatchById(Long id) {
        return matchRepository.findById(id);
    }
    
    public List<Match> getMatchesByTeam(Long teamId) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found"));
        return matchRepository.findMatchesByTeam(team);
    }
    
    public List<Match> getMatchesByStatus(MatchStatus status) {
        return matchRepository.findByStatus(status);
    }
    
    public List<Match> getMatchesByPool(Integer poolNumber) {
        return matchRepository.findByPoolNumber(poolNumber);
    }
    
    public List<Match> getUpcomingMatches() {
        return matchRepository.findUpcomingMatchesByStatus(
                MatchStatus.SCHEDULED, LocalDateTime.now());
    }
    
    @Transactional
    public Match updateMatch(Long id, Match matchDetails) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Match not found"));
        
        match.setMatchDate(matchDetails.getMatchDate());
        match.setVenue(matchDetails.getVenue());
        match.setStatus(matchDetails.getStatus());
        match.setMatchType(matchDetails.getMatchType());
        match.setPoolNumber(matchDetails.getPoolNumber());
        match.setNotes(matchDetails.getNotes());
        match.setUpdatedAt(LocalDateTime.now());
        
        return matchRepository.save(match);
    }
    
    @Transactional
    public Match updateMatchScore(Long id, Integer team1Score, Integer team1Wickets, 
                                  Double team1Overs, Integer team2Score, 
                                  Integer team2Wickets, Double team2Overs) {
        Match match = matchRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Match not found"));
        
        match.setTeam1Score(team1Score);
        match.setTeam1Wickets(team1Wickets);
        match.setTeam1Overs(team1Overs);
        match.setTeam2Score(team2Score);
        match.setTeam2Wickets(team2Wickets);
        match.setTeam2Overs(team2Overs);
        match.setUpdatedAt(LocalDateTime.now());
        
        return matchRepository.save(match);
    }
    
    @Transactional
    public Match declareWinner(Long matchId, Long winnerId) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new RuntimeException("Match not found"));
        
        Team winner = teamRepository.findById(winnerId)
                .orElseThrow(() -> new RuntimeException("Winner team not found"));
        
        match.setWinner(winner);
        match.setStatus(MatchStatus.COMPLETED);
        match.setUpdatedAt(LocalDateTime.now());
        
        return matchRepository.save(match);
    }
    
    @Transactional
    public void deleteMatch(Long id) {
        if (!matchRepository.existsById(id)) {
            throw new RuntimeException("Match not found");
        }
        matchRepository.deleteById(id);
    }
}
