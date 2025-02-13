package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Exercise;
import be.kdg.bookaneers.dto.ExerciseDto;
import be.kdg.bookaneers.dto.LetterDto;
import be.kdg.bookaneers.repositories.ExerciseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;

    public ExerciseService(ExerciseRepository exerciseRepository) {
        this.exerciseRepository = exerciseRepository;
    }

    public List<Exercise> findAll() {
        return exerciseRepository.findAll();
    }

    public Optional<ExerciseDto> findById(UUID id) {
        var optExercise = exerciseRepository.findById(id);
        return optExercise.map(exercise -> {
            var letters = exercise.getLetters().stream()
                    .map(letter -> new LetterDto(letter.getCharacter(), letter.isFound()))
                    .toList();
            var synonymString = new StringBuilder();
            var synonyms = exercise.getSynonyms();
            for (int i = 0; i < exercise.getSynonyms().size(); i++) {
                synonymString.append(synonyms.get(i) + ", ");
            }
            synonymString.delete(synonymString.length() - 2, synonymString.length());
            return new ExerciseDto(exercise.getFlowerStage(), exercise.getSentence(), synonymString.toString(),
                    exercise.getGuessedLetters(), letters);
        });
    }

    public Exercise save(Exercise exercise) {
        return exerciseRepository.save(exercise);
    }

    public void deleteById(UUID id) {
        exerciseRepository.deleteById(id);
    }

    public Optional<ExerciseDto> findSample() {
        var sample = exerciseRepository.findById(UUID.fromString("a1b2c3d4-e5f6-7890-1234-567890abcdef"));
        return sample.map(example -> {
            var letters = example.getLetters().stream()
                    .map(letter -> new LetterDto(letter.getCharacter(), letter.isFound()))
                    .toList();
            var synonymString = new StringBuilder();
            var synonyms = example.getSynonyms();
            for (int i = 0; i < example.getSynonyms().size(); i++) {
                synonymString.append(synonyms.get(i) + ", ");
            }
            synonymString.delete(synonymString.length() - 2, synonymString.length());
            return new ExerciseDto(example.getFlowerStage(), example.getSentence(), synonymString.toString(),
                    example.getGuessedLetters(), letters);
        });
    }
}