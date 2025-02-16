package be.kdg.bookaneers.controller;

import be.kdg.bookaneers.domain.Exercise;
import be.kdg.bookaneers.dto.ExerciseDto;
import be.kdg.bookaneers.dto.ExerciseRequestDto;
import be.kdg.bookaneers.services.ExerciseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/exercises")
public class ExercisesController {
    private final ExerciseService exerciseService;

    public ExercisesController(ExerciseService exerciseService) {
        this.exerciseService = exerciseService;
    }

    @GetMapping("sample")
    public ResponseEntity<ExerciseDto> getSampleExercise() {
        return exerciseService.findSample().map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("{id}")
    public ResponseEntity<ExerciseDto> getExerciseById(@PathVariable UUID id) {
        return exerciseService.findById(id).map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @PostMapping("/create")
    public ExerciseDto createExerciseFromWord(@RequestBody ExerciseRequestDto requestDto) {
        return exerciseService.createExerciseFromWord(requestDto.word(), requestDto.textId());
    }

}
