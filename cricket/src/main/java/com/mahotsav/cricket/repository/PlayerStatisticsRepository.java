package com.mahotsav.cricket.repository;

import com.mahotsav.cricket.entity.Player;
import com.mahotsav.cricket.entity.PlayerStatistics;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerStatisticsRepository extends JpaRepository<PlayerStatistics, Long> {
    
    Optional<PlayerStatistics> findByPlayer(Player player);
    
    @Query("SELECT ps FROM PlayerStatistics ps ORDER BY ps.totalRuns DESC")
    List<PlayerStatistics> findTopBatsmen();
    
    @Query("SELECT ps FROM PlayerStatistics ps ORDER BY ps.wicketsTaken DESC")
    List<PlayerStatistics> findTopBowlers();
    
    @Query("SELECT ps FROM PlayerStatistics ps ORDER BY (ps.catches + ps.runOuts + ps.stumpings) DESC")
    List<PlayerStatistics> findTopFielders();
}
