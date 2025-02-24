package be.kdg.bookaneers.dto;

import be.kdg.bookaneers.domain.enums.TeamRole;

public record TeamDto(TeamRole role, int score, int playerCount) {
}
