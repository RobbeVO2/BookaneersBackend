package be.kdg.bookaneers.dto;

import java.util.UUID;

public record ExerciseRequestDto(String word, UUID textId) {
}
