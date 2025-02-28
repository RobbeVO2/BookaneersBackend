package be.kdg.bookaneers.domain;

import be.kdg.bookaneers.domain.enums.TeamRole;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
public class Team {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private int playerCount;
    private int score;
    @ManyToOne
    private Game game;
    private TeamRole role;
}

