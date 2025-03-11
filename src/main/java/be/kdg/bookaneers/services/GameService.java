package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Game;
import be.kdg.bookaneers.domain.enums.GameType;
import be.kdg.bookaneers.domain.Team;
import be.kdg.bookaneers.domain.enums.TeamRole;
import be.kdg.bookaneers.dto.GameDto;
import be.kdg.bookaneers.dto.GamePlayerStatsDto;
import be.kdg.bookaneers.dto.GameRequestDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.repositories.ExerciseRepository;
import be.kdg.bookaneers.repositories.GameRepository;
import be.kdg.bookaneers.repositories.TeamRepository;
import be.kdg.bookaneers.repositories.TextRepository;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final TextRepository textRepository;
    private final TeamRepository teamRepository;
    private final ExerciseRepository exerciseRepository;
    private final MapperService mapperService;
    private final GameStatsService gameStatsService;
    private static final String ALPHA_NUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public GameService(GameRepository gameRepository, TextRepository textRepository, TeamRepository teamRepository, ExerciseRepository exerciseRepository, MapperService mapperService, GameStatsService gameStatsService) {
        this.gameRepository = gameRepository;
        this.textRepository = textRepository;
        this.teamRepository = teamRepository;
        this.exerciseRepository = exerciseRepository;
        this.mapperService = mapperService;
        this.gameStatsService = gameStatsService;
    }

    public List<Game> findAll() {
        return gameRepository.findAll();
    }

    public GameDto findById(UUID id) throws NotFoundException {
        return gameRepository.findByIdWithTeams(id).map(game -> {
            var optText = textRepository.findByGameId(id);
            if (optText.isEmpty()) throw new NotFoundException("no text linked to game with ID: " + id);
            game.setText(optText.get());
            return mapperService.mapToGameDto(game);
        }).orElseThrow(() -> new NotFoundException("no game with ID: " + id));
    }

    public void deleteById(UUID id) {
        gameRepository.deleteById(id);
    }

    public UUID create(GameRequestDto gameRequestDto) {
        return textRepository.findById(gameRequestDto.textId()).map(text -> {
            var teams = new ArrayList<Team>();

            if (gameRequestDto.gameType().equals(GameType.MULTIPLAYER)) {
                var teacher = new Team();
                teacher.setRole(TeamRole.LEERKRACHT);
                teacher.setScore(0);
                teacher.setPlayerCount(1);
                teamRepository.save(teacher);
                teams.add(teacher);
            }

            var bookaneers = new Team();
            bookaneers.setRole(TeamRole.LEESROVERS);
            bookaneers.setScore(0);
            bookaneers.setPlayerCount(gameRequestDto.playerCount());
            teamRepository.save(bookaneers);
            teams.add(bookaneers);

            var game = new Game();
            game.setText(text);
            game.setCode(generateCode());
            game.setTeams(teams);
            game.setType(gameRequestDto.gameType());
            game = gameRepository.save(game);

            for (var team:teams) {
                team.setGame(game);
                teamRepository.save(team);
            }

            var textGames = text.getGames();
            textGames.add(game);

            textRepository.save(text);

            return game.getId();
        }).orElseThrow(() -> new NotFoundException("unable to create new Game: text with ID " + gameRequestDto.textId() + " does not exist"));
    }

    private static String generateCode() {
        StringBuilder sb = new StringBuilder(4);
        for (int j = 0; j < 8; j++) {
            int index = RANDOM.nextInt(ALPHA_NUMERIC.length());
            sb.append(ALPHA_NUMERIC.charAt(index));
        }
        sb.insert(4, "-");
        return sb.toString();
    }

    public UUID join(String code) {
        return gameRepository.findByCodeWithTeams(code).map(game -> {
            if (game.getType() == GameType.SINGLE_PLAYER) throw new BadRequestException("spel " + code + " is enkel speler");
            var bookaneers = game.getTeams().stream().filter(team -> team.getRole().equals(TeamRole.LEESROVERS)).toList();
            var bookaneersTeam = bookaneers.get(0);
            bookaneersTeam.setPlayerCount(bookaneersTeam.getPlayerCount() + 1);
            teamRepository.save(bookaneersTeam);
            return gameRepository.save(game).getId();
        }).orElseThrow(() -> new BadRequestException("ongeldige code: " + code));
    }
    public void updateTeamScore(UUID gameId, boolean wordGuessed) {
        Game game = gameRepository.findByIdWithTeams(gameId)
                .orElseThrow(() -> new NotFoundException("Game with ID " + gameId + " not found"));

        Team bookaneers = game.getTeams().stream()
                .filter(team -> team.getRole() == TeamRole.LEESROVERS)
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Leesrovers team not found"));

        if (game.getType().equals(GameType.MULTIPLAYER)) {
            Team teacher = game.getTeams().stream()
                    .filter(team -> team.getRole() == TeamRole.LEERKRACHT)
                    .findFirst()
                    .orElseThrow(() -> new NotFoundException("Leerkracht team not found"));

            if (wordGuessed) {
                bookaneers.setScore(bookaneers.getScore() + 1);
            } else {
                teacher.setScore(teacher.getScore() + 1);
            }

            teamRepository.save(teacher);
        } else if (wordGuessed) {
            bookaneers.setScore(bookaneers.getScore() + 1);
        }

        teamRepository.save(bookaneers);
    }

    public List<GamePlayerStatsDto> findByCode(String code) {
        return gameRepository.findByCodeWithTeams(code)
                .map(game -> {
                    var exercises = exerciseRepository.findByGameWithLetters(game);
                    game.setExercises(exercises);
                    return gameStatsService.gatherGameStatsList(game);
                })
                .orElseThrow(() -> new NotFoundException("unable to find game with code " + code));
    }
}