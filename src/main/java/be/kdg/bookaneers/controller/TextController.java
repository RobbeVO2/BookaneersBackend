package be.kdg.bookaneers.controller;

import be.kdg.bookaneers.domain.Text;
import be.kdg.bookaneers.dto.ExerciseDto;
import be.kdg.bookaneers.dto.TextDto;
import be.kdg.bookaneers.services.TextService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/texts")
public class TextController {
    private final TextService textService;

    public TextController(TextService textService) {
        this.textService = textService;
    }

    @GetMapping()
    public ResponseEntity<List<TextDto>> getAllText() {
        return ResponseEntity.ok(textService.getAllTexts());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Optional<TextDto>> getTextById(UUID id) {
        return ResponseEntity.ok(textService.getTextById(id));
    }
}
