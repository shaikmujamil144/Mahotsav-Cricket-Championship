package com.mahotsav.cricket.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tournaments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tournament {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Tournament name is required")
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private LocalDate startDate;
    
    @Column(nullable = false)
    private LocalDate endDate;
    
    @Column(nullable = false)
    private String location;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TournamentStatus status = TournamentStatus.UPCOMING;
    
    private Integer numberOfPools;
    private Integer teamsPerPool;
    
    @Column(length = 2000)
    private String description;
    
    @Column(length = 1000)
    private String rules;
    
    @Column(name = "registration_deadline")
    private LocalDate registrationDeadline;
    
    @Column(name = "max_teams")
    private Integer maxTeams;
    
    @Column(name = "entry_fee")
    private Double entryFee;
    
    @Column(name = "prize_money")
    private Double prizeMoney;
    
    @ManyToMany
    @JoinTable(
        name = "tournament_teams",
        joinColumns = @JoinColumn(name = "tournament_id"),
        inverseJoinColumns = @JoinColumn(name = "team_id")
    )
    private List<Team> participatingTeams = new ArrayList<>();
    
    public enum TournamentStatus {
        UPCOMING,
        REGISTRATION_OPEN,
        REGISTRATION_CLOSED,
        IN_PROGRESS,
        COMPLETED,
        CANCELLED
    }
}
