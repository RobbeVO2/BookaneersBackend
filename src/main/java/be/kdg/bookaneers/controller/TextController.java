package be.kdg.bookaneers.controller;

import be.kdg.bookaneers.dto.TextDataDto;
import be.kdg.bookaneers.dto.TextDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.services.TextService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/texts")
@Slf4j
public class TextController {
    private final TextService textService;

    public TextController(TextService textService) {
        this.textService = textService;
    }

    @GetMapping
    public ResponseEntity<List<TextDto>> getAllText() {
        return ResponseEntity.ok(textService.getAllTexts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TextDataDto> getTextById(@PathVariable UUID id) {
        return textService.getTextById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> createText(@RequestBody TextDataDto textDto) {
        try {
            textService.create(textDto);
            return ResponseEntity.ok("successfully added text");
        } catch (BadRequestException e) {
            log.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> editText(@PathVariable UUID id, @RequestBody TextDataDto textDto) {
        try {
            textService.updateText(id, textDto);
            return ResponseEntity.ok("successfully updated text");
        } catch (NotFoundException e) {
            log.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteText(@PathVariable UUID id) {
        try {
            textService.deleteById(id);
            return ResponseEntity.ok("successfully deleted text");
        } catch (NotFoundException e) {
            log.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
