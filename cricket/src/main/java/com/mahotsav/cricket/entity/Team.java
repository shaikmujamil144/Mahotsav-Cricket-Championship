package com.mahotsav.cricket.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "teams")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Team {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Team name is required")
    @Column(nullable = false)
    private String teamName;
    
    @NotBlank(message = "Institute name is required")
    @Column(nullable = false)
    private String instituteName;
    
    @NotBlank(message = "Captain name is required")
    @Column(nullable = false)
    private String captain;
    
    @NotBlank(message = "Vice-captain name is required")
    @Column(nullable = false)
    private String viceCaptain;
    
    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Player> players = new ArrayList<>();
    
    private Integer poolNumber;
    
    private Boolean promoted = false;
    
    // Helper methods for managing players
    public void addPlayer(Player player) {
        players.add(player);
        player.setTeam(this);
    }
    
    public void removePlayer(Player player) {
        players.remove(player);
        player.setTeam(null);
    }
}
