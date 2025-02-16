package be.kdg.bookaneers.dto;

import be.kdg.bookaneers.domain.Stage;

import java.util.List;

public record ExerciseDto(
        Stage flowerStage,
        String sentence,
        String synonyms,
        char[] guessedLetters,
        List<LetterDto> letters
) {
}
