package be.kdg.bookaneers.dto;

import java.util.List;

public record GamePlayerStatsDto(
        List<ExercisePlayerStatsDto> exercisePlayerStats,
        int playerNr
) {}
