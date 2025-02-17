package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Exercise;
import be.kdg.bookaneers.domain.Letter;
import be.kdg.bookaneers.domain.Stage;
import be.kdg.bookaneers.domain.Text;
import be.kdg.bookaneers.dto.ExerciseDto;
import be.kdg.bookaneers.dto.LetterDto;
import be.kdg.bookaneers.repositories.ExerciseRepository;
import be.kdg.bookaneers.repositories.LetterRepository;
import be.kdg.bookaneers.repositories.TextRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final ChatService chatService;
    private final TextRepository textRepository;
    private final LetterRepository letterRepository;

    public ExerciseService(ExerciseRepository exerciseRepository, ChatService chatService, TextRepository textRepository, LetterRepository letterRepository) {
        this.exerciseRepository = exerciseRepository;
        this.chatService = chatService;
        this.textRepository = textRepository;
        this.letterRepository = letterRepository;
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
            return new ExerciseDto(exercise.getId(),exercise.getFlowerStage(), exercise.getSentence(), synonymString.toString(),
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
            return new ExerciseDto(example.getId(),example.getFlowerStage(), example.getSentence(), synonymString.toString(),
                    example.getGuessedLetters(), letters);
        });
    }

    public ExerciseDto createExerciseFromWord(String word, UUID textId) {
        String sentenceWithWord = findSentenceContainingWord(word, textId);

        Exercise exercise = new Exercise();
        exercise.setFlowerStage(Stage.EMPTY);
        exercise.setSentence(sentenceWithWord);
        List<Letter> letters = new ArrayList<>();
        for (char c : word.toCharArray()) {
            Letter letter= new Letter(c, false);
            letters.add(letter);
        }
        letterRepository.saveAll(letters);
        exercise.setLetters(letters);

        String synonyms = chatService.synonym(word);
        exercise.setSynonyms(List.of(synonyms.split(", ")));

        Exercise savedExercise = exerciseRepository.save(exercise);

        letters.forEach(letter -> {
            letter.setExercise(savedExercise);
            letterRepository.save(letter);
        });

        return convertToDto(savedExercise);
    }


    private String findSentenceContainingWord(String word, UUID textId) {
        Optional<Text> optionalText = textRepository.findById(textId);
        if (optionalText.isEmpty()) {
            throw new IllegalArgumentException("Text not found for the given ID");
        }

        Text text = optionalText.get();
        String[] sentences = text.getContent().split("\\. ");
        String sentenceWithWord = Arrays.stream(sentences)
                .filter(sentence -> sentence.contains(word))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No sentence found containing the word"));

        return sentenceWithWord.replace(word, "_");
    }
    private ExerciseDto convertToDto(Exercise exercise) {
        List<LetterDto> letterDtos = exercise.getLetters().stream()
                .map(letter -> new LetterDto(letter.getCharacter(), letter. isFound()))
                .collect(Collectors.toList());

        return new ExerciseDto(
                exercise.getId(),
                exercise.getFlowerStage(),
                exercise.getSentence(),
                String.join(", ", exercise.getSynonyms()),
                exercise.getGuessedLetters(),
                letterDtos
        );
    }

}