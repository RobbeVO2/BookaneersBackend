package be.kdg.bookaneers.dto;

import be.kdg.bookaneers.domain.TeamRole;

public record TeamDto(TeamRole role, int score, int playerCount) {
}
