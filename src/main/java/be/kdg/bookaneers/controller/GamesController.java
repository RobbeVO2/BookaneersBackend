package be.kdg.bookaneers.controller;

import be.kdg.bookaneers.dto.GameDto;
import be.kdg.bookaneers.dto.GamePlayerStatsDto;
import be.kdg.bookaneers.dto.GameRequestDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.services.GameService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/games")
@Slf4j
public class GamesController {
    private final GameService service;

    public GamesController(GameService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<GameDto> getGameById(@PathVariable UUID id) {
        try {
            return ResponseEntity.ok(service.findById(id));
        } catch (NotFoundException e) {
            log.error(e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<UUID> createGame(@RequestBody GameRequestDto gameRequestDto) {
        try {
            return ResponseEntity.ok(service.create(gameRequestDto));
        } catch (NotFoundException e) {
            log.error(e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/join/{code}")
    public ResponseEntity<UUID> joinGame(@PathVariable String code) {
        try {
            return ResponseEntity.ok(service.join(code));
        } catch (BadRequestException e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    @PutMapping("/{gameId}/update-score")
    public ResponseEntity<Void> updateScore(@PathVariable UUID gameId, @RequestBody boolean wordGuessed) {
        service.updateTeamScore(gameId, wordGuessed);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/stats/{id}")
    public ResponseEntity<List<GamePlayerStatsDto>> getGameStats(@PathVariable UUID id) {
        try {
            return ResponseEntity.ok(service.gatherStats(id));
        } catch (NotFoundException e) {
            log.error(e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
