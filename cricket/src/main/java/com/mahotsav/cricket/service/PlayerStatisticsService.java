package com.mahotsav.cricket.service;

import com.mahotsav.cricket.entity.Player;
import com.mahotsav.cricket.entity.PlayerStatistics;
import com.mahotsav.cricket.repository.PlayerRepository;
import com.mahotsav.cricket.repository.PlayerStatisticsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PlayerStatisticsService {
    
    private final PlayerStatisticsRepository statisticsRepository;
    private final PlayerRepository playerRepository;
    
    @Transactional
    public PlayerStatistics createOrUpdateStatistics(Long playerId, PlayerStatistics stats) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        
        Optional<PlayerStatistics> existing = statisticsRepository.findByPlayer(player);
        
        if (existing.isPresent()) {
            PlayerStatistics existingStats = existing.get();
            updateStatistics(existingStats, stats);
            return statisticsRepository.save(existingStats);
        } else {
            stats.setPlayer(player);
            return statisticsRepository.save(stats);
        }
    }
    
    private void updateStatistics(PlayerStatistics existing, PlayerStatistics newStats) {
        // Batting
        existing.setMatchesPlayed(existing.getMatchesPlayed() + newStats.getMatchesPlayed());
        existing.setTotalRuns(existing.getTotalRuns() + newStats.getTotalRuns());
        existing.setHighestScore(Math.max(existing.getHighestScore(), newStats.getHighestScore()));
        existing.setCenturies(existing.getCenturies() + newStats.getCenturies());
        existing.setHalfCenturies(existing.getHalfCenturies() + newStats.getHalfCenturies());
        existing.setBallsFaced(existing.getBallsFaced() + newStats.getBallsFaced());
        existing.setFours(existing.getFours() + newStats.getFours());
        existing.setSixes(existing.getSixes() + newStats.getSixes());
        
        // Bowling
        existing.setWicketsTaken(existing.getWicketsTaken() + newStats.getWicketsTaken());
        existing.setBallsBowled(existing.getBallsBowled() + newStats.getBallsBowled());
        existing.setRunsConceded(existing.getRunsConceded() + newStats.getRunsConceded());
        existing.setMaidenOvers(existing.getMaidenOvers() + newStats.getMaidenOvers());
        existing.setFiveWicketHauls(existing.getFiveWicketHauls() + newStats.getFiveWicketHauls());
        
        // Fielding
        existing.setCatches(existing.getCatches() + newStats.getCatches());
        existing.setRunOuts(existing.getRunOuts() + newStats.getRunOuts());
        existing.setStumpings(existing.getStumpings() + newStats.getStumpings());
    }
    
    public Optional<PlayerStatistics> getStatisticsByPlayerId(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        return statisticsRepository.findByPlayer(player);
    }
    
    public List<PlayerStatistics> getTopBatsmen(int limit) {
        List<PlayerStatistics> all = statisticsRepository.findTopBatsmen();
        return all.stream().limit(limit).toList();
    }
    
    public List<PlayerStatistics> getTopBowlers(int limit) {
        List<PlayerStatistics> all = statisticsRepository.findTopBowlers();
        return all.stream().limit(limit).toList();
    }
    
    public List<PlayerStatistics> getTopFielders(int limit) {
        List<PlayerStatistics> all = statisticsRepository.findTopFielders();
        return all.stream().limit(limit).toList();
    }
    
    @Transactional
    public void deleteStatistics(Long playerId) {
        Player player = playerRepository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Player not found"));
        statisticsRepository.findByPlayer(player)
                .ifPresent(statisticsRepository::delete);
    }
}
