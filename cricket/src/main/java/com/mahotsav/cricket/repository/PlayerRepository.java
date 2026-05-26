package com.mahotsav.cricket.repository;

import com.mahotsav.cricket.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerRepository extends JpaRepository<Player, Long> {
    
    List<Player> findByTeamId(Long teamId);
    
    boolean existsByRegistrationNumber(String registrationNumber);
    
    List<Player> findByBranch(String branch);
    
    List<Player> findByYear(Integer year);
    
    List<Player> findByNameContainingIgnoreCase(String name);
    
    Optional<Player> findByRegistrationNumber(String registrationNumber);
    
    List<Player> findBySection(String section);
}
