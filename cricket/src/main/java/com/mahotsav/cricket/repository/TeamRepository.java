package com.mahotsav.cricket.repository;

import com.mahotsav.cricket.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long> {
    
    List<Team> findByInstituteName(String instituteName);
    
    List<Team> findByPoolNumber(Integer poolNumber);
    
    List<Team> findByPromotedTrue();
    
    boolean existsByTeamName(String teamName);
    
    List<Team> findByTeamNameContainingIgnoreCase(String teamName);
    
    List<Team> findByCaptain(String captain);
}
