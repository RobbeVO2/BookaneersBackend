package be.kdg.bookaneers.dto;

public record ExerciseStatsDto(ExerciseDto exerciseDto, int wrongGuesses, boolean isWordGuessed) {
}
