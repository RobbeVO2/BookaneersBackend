package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Game;
import be.kdg.bookaneers.dto.GameDto;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.repositories.GameRepository;
import be.kdg.bookaneers.repositories.TextRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class GameService {

    private final GameRepository gameRepository;
    private final TextRepository textRepository;
    private final MapperService mapperService;

    public GameService(GameRepository gameRepository, TextRepository textRepository, MapperService mapperService) {
        this.gameRepository = gameRepository;
        this.textRepository = textRepository;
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

    public Game save(Game game) {
        return gameRepository.save(game);
    }

    public void deleteById(UUID id) {
        gameRepository.deleteById(id);
    }
}