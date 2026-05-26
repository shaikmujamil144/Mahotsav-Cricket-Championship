package com.mahotsav.cricket.repository;

import com.mahotsav.cricket.entity.Tournament;
import com.mahotsav.cricket.entity.Tournament.TournamentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TournamentRepository extends JpaRepository<Tournament, Long> {
    
    List<Tournament> findByStatus(TournamentStatus status);
    
    List<Tournament> findByStartDateBetween(LocalDate start, LocalDate end);
    
    List<Tournament> findByLocation(String location);
    
    List<Tournament> findByOrderByStartDateDesc();
}
