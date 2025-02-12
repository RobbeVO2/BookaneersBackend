package be.kdg.bookaneers.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
public class Exercise {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private Stage flowerStage;
    private String sentence;
    @ElementCollection
    private List<String> synonyms;
    private char[] guessedLetters;
    @OneToMany
    private List<Letter> letter;
    @ManyToOne
    private Game game;
}
