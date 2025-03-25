package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Text;
import be.kdg.bookaneers.dto.TextDataDto;
import be.kdg.bookaneers.dto.TextDto;
import be.kdg.bookaneers.exceptions.BadRequestException;
import be.kdg.bookaneers.exceptions.NotFoundException;
import be.kdg.bookaneers.repositories.TextRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TextService {

    private final TextRepository textRepository;

    public TextService(TextRepository textRepository) {
        this.textRepository = textRepository;
    }

    public List<TextDto> getAllTexts() {
        return textRepository.findAllOrdered().stream()
                .map(text -> new TextDto(text.getTitle(), text.getContent(), text.getId()))
                .toList();
    }

    public Optional<TextDataDto> getTextById(UUID id) {
        return textRepository.findById(id)
                .map(text -> new TextDataDto(text.getTitle(), text.getContent()));
    }

    public Text save(Text text) {
        return textRepository.save(text);
    }

    public Text deleteById(UUID id) throws NotFoundException {
        return textRepository.findById(id).map(text -> {
            textRepository.deleteById(id);
            return text;
        }).orElseThrow(() -> new NotFoundException("unable to find text with id " + id));
    }

    public void create(TextDataDto textDto) {
        var optText = textRepository.findByTitle(textDto.title());
        if (optText.isEmpty()) {
            var text = new Text();
            var textConcat = textDto.content().replaceAll("\\s+", " ");
            text.setContent(textConcat);
            text.setTitle(textDto.title());
            textRepository.save(text);
        } else throw new BadRequestException("text with title " + textDto.title() + " already exists");
    }

    public Text updateText(UUID id, TextDataDto textDto) throws NotFoundException{
        return textRepository.findById(id)
                .map(text -> {
                    text.setTitle(textDto.title());
                    text.setContent(textDto.content());
                    return textRepository.save(text);
                }).orElseThrow(() -> new NotFoundException("unable to find text with id " + id));
    }
}