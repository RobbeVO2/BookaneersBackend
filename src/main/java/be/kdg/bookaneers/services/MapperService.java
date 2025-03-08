package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.*;
import be.kdg.bookaneers.domain.enums.TeamRole;
import be.kdg.bookaneers.dto.*;
import be.kdg.bookaneers.exceptions.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MapperService {
    public TextDataDto mapToTextDto(Text text) {
        return new TextDataDto(text.getTitle(), text.getContent());
    }

    public List<TeamDto> mapToTeamDtos(List<Team> teams) {
        var result = new ArrayList<TeamDto>();
        teams.forEach(team -> result.add(new TeamDto(team.getRole(), team.getScore(), team.getPlayerCount())));
        return result;
    }

    public GameDto mapToGameDto(Game game) {
        return new GameDto(mapToTextDto(game.getText()), mapToTeamDtos(game.getTeams()), game.getCode(), game.getType());
    }

    public AccountDto mapToAccountDto(Account account) {
        return new AccountDto(account.getName(), account.getRole());
    }

    public ExerciseDto mapToExerciseDto(Exercise exercise) {
        List<LetterDto> letterDtos = exercise.getLetters().stream()
                .map(letter -> new LetterDto(letter.getCharacter(), letter. isFound()))
                .toList();

        return new ExerciseDto(
                exercise.getId(),
                exercise.getFlowerStage(),
                exercise.getSentence(),
                String.join(", ", exercise.getSynonyms()),
                exercise.getGuessedLetters(),
                letterDtos
        );
    }

    public ExerciseStatsDto mapToExerciseStatsDto(Exercise exercise) {
        return new ExerciseStatsDto(mapToExerciseDto(exercise), exercise.getFlowerStage().ordinal(), exercise.isWordGuessed());
    }

    public List<GamePlayerStatsDto> mapToGamePlayerStatsDtos(Game game) {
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
            gamePlayerStatsList.add(new GamePlayerStatsDto(exercisePlayerStats));
        }
        return gamePlayerStatsList;
    }

    private List<ExercisePlayerStatsDto> fillExercisePlayerStats(int players, List<Exercise> exercises, int i, List<ExercisePlayerStatsDto> exercisePlayerStats) {
        for (var exercise: exercises) {
            String word = constructWord(exercise);
            int rounds = calculateTurns(players, i, exercise);
            int correctGuesses = calculateCorrectGuesses(i, exercise, word);
            exercisePlayerStats.add(new ExercisePlayerStatsDto(word, rounds, correctGuesses));
        }
        return exercisePlayerStats;
    }

    private int calculateCorrectGuesses(int i, Exercise exercise, String word) {
        var correctGuesses = new AtomicInteger();
        var filteredList = new ArrayList<>();
        for (int index = 0; index < exercise.getGuessedLetters().length; index++) {
            if ((index + 1) % i != 0) {
                filteredList.add(exercise.getGuessedLetters()[index]);
            }
        }
        filteredList.forEach(guess -> {
            if (word.contains(guess.toString())) correctGuesses.getAndIncrement();
        });
        return correctGuesses.get();
    }

    private int calculateTurns(int players, int i, Exercise exercise) {
        var guesses = exercise.getGuessedLetters().length;
        int rounds = guesses / players;
        int remainingTurns = guesses - rounds * players;
        if (remainingTurns >= i) rounds++;
        return rounds;
    }

    private String constructWord(Exercise exercise) {
        var wordBuilder = new StringBuilder();
        exercise.getLetters().forEach(letter -> wordBuilder.append(letter.getCharacter()));
        return wordBuilder.toString();
    }
}
