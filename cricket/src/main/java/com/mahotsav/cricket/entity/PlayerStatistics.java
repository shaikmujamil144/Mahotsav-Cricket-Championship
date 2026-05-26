package com.mahotsav.cricket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "player_statistics")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerStatistics {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "player_id", nullable = false, unique = true)
    private Player player;
    
    // Batting Statistics
    private Integer matchesPlayed = 0;
    private Integer totalRuns = 0;
    private Integer highestScore = 0;
    private Integer centuries = 0;
    private Integer halfCenturies = 0;
    private Integer ballsFaced = 0;
    private Integer fours = 0;
    private Integer sixes = 0;
    
    // Bowling Statistics
    private Integer wicketsTaken = 0;
    private Integer ballsBowled = 0;
    private Integer runsConceded = 0;
    private Integer maidenOvers = 0;
    private Integer bestBowlingWickets = 0;
    private Integer bestBowlingRuns = 0;
    private Integer fiveWicketHauls = 0;
    
    // Fielding Statistics
    private Integer catches = 0;
    private Integer runOuts = 0;
    private Integer stumpings = 0;
    
    // Calculated fields
    public Double getBattingAverage() {
        if (matchesPlayed == 0) return 0.0;
        return (double) totalRuns / matchesPlayed;
    }
    
    public Double getStrikeRate() {
        if (ballsFaced == 0) return 0.0;
        return ((double) totalRuns / ballsFaced) * 100;
    }
    
    public Double getBowlingAverage() {
        if (wicketsTaken == 0) return 0.0;
        return (double) runsConceded / wicketsTaken;
    }
    
    public Double getEconomy() {
        if (ballsBowled == 0) return 0.0;
        double overs = ballsBowled / 6.0;
        return runsConceded / overs;
    }
}
