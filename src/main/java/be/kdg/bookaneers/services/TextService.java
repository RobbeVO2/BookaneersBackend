package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Text;
import be.kdg.bookaneers.repositories.TextRepository;
import org.springframework.beans.factory.annotation.Autowired;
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

    public List<Text> findAll() {
        return textRepository.findAll();
    }

    public Optional<Text> findById(UUID id) {
        return textRepository.findById(id);
    }

    public Text save(Text text) {
        return textRepository.save(text);
    }

    public void deleteById(UUID id) {
        textRepository.deleteById(id);
    }
}