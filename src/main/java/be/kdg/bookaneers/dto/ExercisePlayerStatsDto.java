package be.kdg.bookaneers.dto;

public record ExercisePlayerStatsDto(
        String word,
        int turns,
        int correctGuesses
) {}
