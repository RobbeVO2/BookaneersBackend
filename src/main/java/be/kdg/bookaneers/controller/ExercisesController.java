package be.kdg.bookaneers.controller;

import be.kdg.bookaneers.dto.ExerciseDto;
import be.kdg.bookaneers.dto.ExerciseRequestDto;
import be.kdg.bookaneers.services.ExerciseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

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
    public ExerciseDto createExerciseFromWord(@RequestBody ExerciseRequestDto requestDto) {
        return exerciseService.createExerciseFromWord(requestDto.word(), requestDto.gameId());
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
}
