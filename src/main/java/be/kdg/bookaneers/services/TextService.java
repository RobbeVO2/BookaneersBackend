package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Text;
import be.kdg.bookaneers.dto.TextDto;
import be.kdg.bookaneers.repositories.TextRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TextService {

    private final TextRepository textRepository;

    public TextService(TextRepository textRepository) {
        this.textRepository = textRepository;
    }

    public List<TextDto> getAllTexts() {
        return textRepository.findAll().stream()
                .map(text -> new TextDto(text.getTitle(), text.getContent()))
                .collect(Collectors.toList());
    }

    public Optional<TextDto> getTextById(UUID id) {
        return textRepository.findById(id)
                .map(text -> new TextDto(text.getTitle(), text.getContent()));
    }

    public Text save(Text text) {
        return textRepository.save(text);
    }

    public void deleteById(UUID id) {
        textRepository.deleteById(id);
    }

}