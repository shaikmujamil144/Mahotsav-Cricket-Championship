package com.mahotsav.cricket.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStats {
    private Long totalTeams;
    private Long totalPlayers;
    private Long totalMatches;
    private Long upcomingMatches;
    private Long completedMatches;
    private Long activeTournaments;
    private Long totalPools;
    private Long promotedTeams;
}
