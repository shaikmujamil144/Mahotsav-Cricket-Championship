package com.mahotsav.cricket.repository;

import com.mahotsav.cricket.entity.Match;
import com.mahotsav.cricket.entity.Match.MatchStatus;
import com.mahotsav.cricket.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
    
    List<Match> findByStatus(MatchStatus status);
    
    List<Match> findByTeam1OrTeam2(Team team1, Team team2);
    
    List<Match> findByMatchType(String matchType);
    
    List<Match> findByPoolNumber(Integer poolNumber);
    
    List<Match> findByMatchDateBetween(LocalDateTime start, LocalDateTime end);
    
    @Query("SELECT m FROM Match m WHERE m.team1 = :team OR m.team2 = :team")
    List<Match> findMatchesByTeam(@Param("team") Team team);
    
    @Query("SELECT m FROM Match m WHERE m.status = :status AND m.matchDate > :date ORDER BY m.matchDate ASC")
    List<Match> findUpcomingMatchesByStatus(@Param("status") MatchStatus status, @Param("date") LocalDateTime date);
    
    @Query("SELECT m FROM Match m WHERE m.winner = :team")
    List<Match> findMatchesWonByTeam(@Param("team") Team team);
}
