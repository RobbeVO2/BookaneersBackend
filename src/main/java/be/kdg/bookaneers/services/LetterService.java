package be.kdg.bookaneers.services;

import be.kdg.bookaneers.domain.Letter;
import be.kdg.bookaneers.repositories.LetterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class LetterService {

    private final LetterRepository letterRepository;

    public LetterService(LetterRepository letterRepository) {
        this.letterRepository = letterRepository;
    }

    public List<Letter> findAll() {
        return letterRepository.findAll();
    }

    public Optional<Letter> findById(UUID id) {
        return letterRepository.findById(id);
    }

    public Letter save(Letter letter) {
        return letterRepository.save(letter);
    }

    public void deleteById(UUID id) {
        letterRepository.deleteById(id);
    }
}