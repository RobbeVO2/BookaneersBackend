package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Exercise;
import be.kdg.bookaneers.domain.Letter;
import be.kdg.bookaneers.domain.enums.Stage;
import be.kdg.bookaneers.domain.Text;
import be.kdg.bookaneers.dto.ExerciseDto;
import be.kdg.bookaneers.dto.ExerciseStatsDto;
import be.kdg.bookaneers.dto.LetterDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.repositories.ExerciseRepository;
import be.kdg.bookaneers.repositories.GameRepository;
import be.kdg.bookaneers.repositories.LetterRepository;
import be.kdg.bookaneers.repositories.TextRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final ChatService chatService;
    private final GameRepository gameRepository;
    private final LetterRepository letterRepository;
    private final MapperService mapperService;
    private static final Stage[] STAGES = Stage.values();

    public ExerciseService(ExerciseRepository exerciseRepository, ChatService chatService, TextRepository textRepository, GameRepository gameRepository, LetterRepository letterRepository, MapperService mapperService) {
        this.exerciseRepository = exerciseRepository;
        this.chatService = chatService;
        this.gameRepository = gameRepository;
        this.letterRepository = letterRepository;
        this.mapperService = mapperService;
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


    public ExerciseDto createExerciseFromWord(String word, UUID gameId) {
        var optGame = gameRepository.findByIdWithText(gameId);
        if (optGame.isPresent()) {
            var game = optGame.get();
            String sentenceWithWord = findSentenceContainingWord(word, game.getText());
            String lowerCaseWord = word.toLowerCase();
            Exercise exercise = new Exercise();
            exercise.setGame(game);
            exercise.setFlowerStage(Stage.EMPTY);
            exercise.setSentence(sentenceWithWord);
            exercise.setGuessedLetters(new char[0]);
            List<Letter> letters = new ArrayList<>();
            for (char c : lowerCaseWord.toCharArray()) {
                Letter letter= new Letter(c, false);
                letters.add(letter);
            }
            letterRepository.saveAll(letters);
            exercise.setLetters(letters);

            String synonyms = chatService.synonym(lowerCaseWord);
            exercise.setSynonyms(new ArrayList<>(List.of(synonyms.split(", "))));

            Exercise savedExercise = exerciseRepository.save(exercise);

            letters.forEach(letter -> {
                letter.setExercise(savedExercise);
                letterRepository.save(letter);
            });

            var gameExercises = game.getExercises();
            gameExercises.add(savedExercise);
            gameRepository.save(game);

            return mapperService.mapToExerciseDto(savedExercise);
        }
        throw new NotFoundException("Game with ID: " + gameId + " does not have a text");
    }


    private String findSentenceContainingWord(String word, Text text) throws BadRequestException {
        String[] sentences = text.getContent().split(
                "(?<=[.?!…])(?=(?:\\s+|\\n+|,\\s+|['\"`]))"
        );

        // Remove surrounding quotes
        for (int i = 0; i < sentences.length; i++) {
            sentences[i] = sentences[i]
                    .replaceAll("[\"'`]?", "")
                    .replaceAll("([.!?:;])?,$", "$1")
                    .trim();
        }

        String sentenceWithWord = Arrays.stream(sentences)
                .filter(sentence -> sentence.contains(word))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("No sentence found containing the word"));

        sentenceWithWord = sentenceWithWord.replaceAll("[.?!…]$", "").trim();

        return sentenceWithWord.replace(word, "_");
    }

    public ExerciseDto guessLetter(UUID exerciseId, char letter) {
        Exercise exercise = exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new NotFoundException("Exercise not found with ID: " + exerciseId));

        for (Letter l : exercise.getLetters()) {
            if (l.getCharacter() == letter) {
                l.setFound(true);
            }
        }

        char[] guessedLetters = exercise.getGuessedLetters();
        char[] newGuessedLetters = Arrays.copyOf(guessedLetters, guessedLetters.length + 1);
        newGuessedLetters[guessedLetters.length] = letter;
        exercise.setGuessedLetters(newGuessedLetters);

        exerciseRepository.save(exercise);

        return mapperService.mapToExerciseDto(exercise);
    }

    public Stage getNextStage(Stage currentStage) {
        int nextIndex = Math.min(currentStage.ordinal() + 1, STAGES.length - 1);
        return STAGES[nextIndex];
    }

    @Transactional
    public ExerciseDto updateFlowerStage(UUID exerciseId) {
        Exercise exercise = exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new NotFoundException("Exercise not found with ID: " + exerciseId));

        Stage currentStage = exercise.getFlowerStage();
        Stage newStage = getNextStage(currentStage);
        exercise.setFlowerStage(newStage);

        exerciseRepository.save(exercise);

        return mapperService.mapToExerciseDto(exercise);
    }

    @Transactional
    public List<ExerciseStatsDto> findByWord(String word) {
        var exercises = new ArrayList<ExerciseStatsDto>();
        var allExercises = exerciseRepository.findAllWithLetters();
        var wordBuilder = new StringBuilder();
        allExercises.forEach(exercise -> {
            var letters = exercise.getLetters();
            letters.forEach(letter -> wordBuilder.append(letter.getCharacter()));
            if (wordBuilder.toString().equals(word))
                exercises.add(mapperService.mapToExerciseStatsDto(exercise));
            wordBuilder.delete(0, wordBuilder.length());
        });
        return exercises;
    }

    public Exercise endExercise(UUID id, boolean isWordGuessed) throws NotFoundException {
        return exerciseRepository.findById(id).map(exercise -> {
            exercise.setWordGuessed(isWordGuessed);
            return exerciseRepository.save(exercise);
        }).orElseThrow(() -> new NotFoundException("unable to find exercise with id " + id));
    }
}