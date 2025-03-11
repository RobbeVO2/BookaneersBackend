package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Exercise;
import be.kdg.bookaneers.domain.Game;
import be.kdg.bookaneers.domain.enums.TeamRole;
import be.kdg.bookaneers.dto.ExercisePlayerStatsDto;
import be.kdg.bookaneers.dto.GamePlayerStatsDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class GameStatsService {
    public List<GamePlayerStatsDto> gatherGameStatsList(Game game) {
        List<GamePlayerStatsDto> gamePlayerStatsList = new ArrayList<>();
        var players = game.getTeams()
                .stream().filter(team -> team.getRole().equals(TeamRole.LEESROVERS))
                .findFirst()
                .orElseThrow(() -> new BadRequestException("game has no LEESROVERS team"))
                .getPlayerCount();
        var exercises = game.getExercises();
        gamePlayerStatsList = fillGamePlayerStatsList(gamePlayerStatsList, players, exercises);
        return gamePlayerStatsList;
    }

    private List<GamePlayerStatsDto> fillGamePlayerStatsList(List<GamePlayerStatsDto> gamePlayerStatsList, int players, List<Exercise> exercises) {
        for (int i = 0; i < players; i++) {
            List<ExercisePlayerStatsDto> exercisePlayerStats = new ArrayList<>();
            exercisePlayerStats = fillExercisePlayerStats(players, exercises, i, exercisePlayerStats);
            gamePlayerStatsList.add(new GamePlayerStatsDto(exercisePlayerStats, i + 1));
        }
        return gamePlayerStatsList;
    }

    private List<ExercisePlayerStatsDto> fillExercisePlayerStats(int players, List<Exercise> exercises, int i, List<ExercisePlayerStatsDto> exercisePlayerStats) {
        for (var exercise: exercises) {
            String word = constructWord(exercise);
            int rounds = calculateTurns(players, i, exercise);
            int correctGuesses = calculateCorrectGuesses(i + 1, exercise, word, players);
            exercisePlayerStats.add(new ExercisePlayerStatsDto(word, rounds, correctGuesses));
        }
        return exercisePlayerStats;
    }

    private int calculateCorrectGuesses(int i, Exercise exercise, String word, int players) {
        var correctGuesses = new AtomicInteger();
        var guessedLetters = new StringBuilder();
        for (var c:exercise.getGuessedLetters()) {
            guessedLetters.append(c);
        }
        var guessedString = guessedLetters.toString();
        var playerGuesses = filterOutSubstring(guessedString, i, players);
        playerGuesses.chars().forEach(guess -> {
            if (word.contains(Character.toString((char) guess))) {
                correctGuesses.getAndIncrement();
            }
        });

        return correctGuesses.get();
    }

    private String filterOutSubstring(String s, int i, int totalPlayers) {
        StringBuilder result = new StringBuilder();

        for (int index = i - 1; index < s.length(); index += totalPlayers) {
            result.append(s.charAt(index));
        }

        return result.toString();
    }

    private int calculateTurns(int players, int i, Exercise exercise) {
        var guesses = exercise.getGuessedLetters().length;
        int rounds = guesses / players;
        int remainingTurns = guesses - rounds * players;
        if (remainingTurns > i) rounds++;
        return rounds;
    }

    private String constructWord(Exercise exercise) {
        var wordBuilder = new StringBuilder();
        exercise.getLetters().forEach(letter -> wordBuilder.append(letter.getCharacter()));
        return wordBuilder.toString();
    }
}
