package be.kdg.bookaneers.domain;

import be.kdg.bookaneers.domain.enums.GameType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(unique = true)
    private String code;
    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Exercise> exercises;
    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    @Size(min = 1, max = 2, message = "A game must have 1 or 2 teams.")
    private List<Team> teams;
    @ManyToOne
    private Text text;
    private GameType type;
}
