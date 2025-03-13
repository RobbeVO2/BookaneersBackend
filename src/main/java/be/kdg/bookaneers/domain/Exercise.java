package be.kdg.bookaneers.domain;

import be.kdg.bookaneers.domain.enums.Stage;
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
    private boolean wordGuessed = false;
    @OneToMany(mappedBy = "exercise", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderColumn(name = "position")
    private List<Letter> letters;
    @ManyToOne
    private Game game;
}
