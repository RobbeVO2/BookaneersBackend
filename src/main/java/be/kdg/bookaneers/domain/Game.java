package be.kdg.bookaneers.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String code;
    @OneToMany(mappedBy = "game")
    private List<Exercise> exercises;
    @OneToMany(mappedBy = "game")
    @Size(min = 1, max = 2, message = "A game must have 1 or 2 teams.")
    private List<Team> teams;
    @OneToMany
    private List<Text> texts;

}
