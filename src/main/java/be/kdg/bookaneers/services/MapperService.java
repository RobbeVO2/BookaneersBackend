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
}
