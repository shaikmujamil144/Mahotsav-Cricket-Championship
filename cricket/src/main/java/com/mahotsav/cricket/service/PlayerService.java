package com.mahotsav.cricket.service;

import com.mahotsav.cricket.entity.Player;
import com.mahotsav.cricket.entity.Team;
import com.mahotsav.cricket.repository.PlayerRepository;
import com.mahotsav.cricket.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PlayerService {
    
    @Autowired
    private PlayerRepository playerRepository;
    
    @Autowired
    private TeamRepository teamRepository;
    
    public Player createPlayer(Player player, Long teamId) {
        if (playerRepository.existsByRegistrationNumber(player.getRegistrationNumber())) {
            throw new RuntimeException("Player with registration number '" + 
                    player.getRegistrationNumber() + "' already exists");
        }
        
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + teamId));
        
        // Check if team already has 15 players
        if (team.getPlayers().size() >= 15) {
            throw new RuntimeException("Team already has maximum 15 players");
        }
        
        player.setTeam(team);
        return playerRepository.save(player);
    }
    
    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }
    
    public Optional<Player> getPlayerById(Long id) {
        return playerRepository.findById(id);
    }
    
    public List<Player> getPlayersByTeam(Long teamId) {
        return playerRepository.findByTeamId(teamId);
    }
    
    public Player updatePlayer(Long id, Player playerDetails) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found with id: " + id));
        
        player.setName(playerDetails.getName());
        player.setYear(playerDetails.getYear());
        player.setBranch(playerDetails.getBranch());
        player.setSection(playerDetails.getSection());
        player.setMobileNumber(playerDetails.getMobileNumber());
        
        return playerRepository.save(player);
    }
    
    public void deletePlayer(Long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Player not found with id: " + id));
        
        playerRepository.deleteById(id);
    }
}
