package be.kdg.bookaneers.dto;

import be.kdg.bookaneers.domain.enums.Stage;

import java.util.List;
import java.util.UUID;

public record ExerciseDto(
        UUID id,
        Stage flowerStage,
        String sentence,
        String synonyms,
        char[] guessedLetters,
        List<LetterDto> letters
) {
}
