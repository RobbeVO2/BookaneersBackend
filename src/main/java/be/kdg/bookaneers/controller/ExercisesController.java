package be.kdg.bookaneers.controller;

import be.kdg.bookaneers.dto.ExerciseDto;
import be.kdg.bookaneers.dto.ExerciseRequestDto;
import be.kdg.bookaneers.dto.ExerciseStatsDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.services.ExerciseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/exercises")
public class ExercisesController {
    private final ExerciseService exerciseService;

    public ExercisesController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }


    @GetMapping("{id}")
    public ResponseEntity<ExerciseDto> getExerciseById(@PathVariable UUID id) {
        return exerciseService.findById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PostMapping("/create")
    public ResponseEntity<ExerciseDto> createExerciseFromWord(@RequestBody ExerciseRequestDto requestDto) {
        try {
            return ResponseEntity.ok(exerciseService.createExerciseFromWord(requestDto.word(), requestDto.gameId()));
        } catch (NotFoundException e) {
            log.error(e.getMessage());
            return ResponseEntity.notFound().build();
        } catch (BadRequestException e) {
            log.error(e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }
    @PostMapping("/{exerciseId}/guess")
    public ResponseEntity<ExerciseDto> guessLetter(@PathVariable UUID exerciseId, @RequestParam char letter) {
        ExerciseDto exerciseDto = exerciseService.guessLetter(exerciseId, letter);
        return ResponseEntity.ok(exerciseDto);
    }
    @PutMapping("/{exerciseId}/flowerStage")
    public ResponseEntity<ExerciseDto> updateFlowerStage(@PathVariable UUID exerciseId) {
        ExerciseDto exerciseDto = exerciseService.updateFlowerStage(exerciseId);
        return ResponseEntity.ok(exerciseDto);
    }

    @GetMapping("/search")
    public ResponseEntity<List<ExerciseStatsDto>> getExercisesOfWord(@RequestParam String word) {
        var exercises = exerciseService.findByWord(word);
        if (exercises.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(exercises);
    }

    @PutMapping("/end/{id}")
    public ResponseEntity<Void> endExercise(@PathVariable UUID id, @RequestBody boolean isWordGuessed) {
        try {
            exerciseService.endExercise(id, isWordGuessed);
            return ResponseEntity.ok().build();
        } catch (NotFoundException e) {
            log.error(e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
