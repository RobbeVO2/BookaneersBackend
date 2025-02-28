package be.kdg.bookaneers.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.checkerframework.common.aliasing.qual.Unique;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@Entity
public class Text {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Unique
    private String title;
    private String content;
    @OneToMany(mappedBy = "text")
    private List<Game> games;
}
