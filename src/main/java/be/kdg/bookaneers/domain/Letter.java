package be.kdg.bookaneers.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Entity
public class Letter {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private char character;
    private boolean found;
    @ManyToOne
    private Exercise exercise;

    public Letter() {
    }

    public Letter(char c, boolean b) {
        this.character = c;
        this.found = b;
    }
}

