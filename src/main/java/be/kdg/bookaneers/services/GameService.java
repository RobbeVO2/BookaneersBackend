package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Game;
import be.kdg.bookaneers.domain.Team;
import be.kdg.bookaneers.domain.TeamRole;
import be.kdg.bookaneers.dto.GameDto;
import be.kdg.bookaneers.exceptions.NotFoundException;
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
    private final MapperService mapperService;
    private static final String ALPHA_NUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    public GameService(GameRepository gameRepository, TextRepository textRepository, TeamRepository teamRepository, MapperService mapperService) {
        this.gameRepository = gameRepository;
        this.textRepository = textRepository;
        this.teamRepository = teamRepository;
        this.mapperService = mapperService;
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

    public GameDto create(UUID textId) {
        return textRepository.findById(textId).map(text -> {
            var teacher = new Team();
            teacher.setRole(TeamRole.TEACHER);
            teacher.setScore(0);
            teacher.setPlayerCount(1);
            teamRepository.save(teacher);

            var game = new Game();
            game.setText(text);
            game.setCode(generateCode());
            game.setTeams(List.of(teacher));
            return mapperService.mapToGameDto(gameRepository.save(game));
        }).orElseThrow(() -> new NotFoundException("unable to create new Game: text with ID " + textId + " does not exist"));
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
}