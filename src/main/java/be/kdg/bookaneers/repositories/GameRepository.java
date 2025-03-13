package be.kdg.bookaneers.repositories;

import be.kdg.bookaneers.domain.Game;
import org.apache.el.stream.Stream;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface GameRepository extends JpaRepository<Game, UUID> {
    @Query("""
    SELECT g
    FROM Game g
    LEFT JOIN FETCH g.teams
    WHERE g.id = :id
    """)
    Optional<Game> findByIdWithTeams(UUID id);

    @Query("""
    SELECT g
    FROM Game g
    LEFT JOIN FETCH g.teams
    WHERE g.code = :code
    """)
    Optional<Game> findByCodeWithTeams(String code);

    @Query("""
    SELECT g
    FROM Game g
    LEFT JOIN FETCH g.text
    WHERE g.id = :id
    """)
    Optional<Game> findByIdWithText(UUID id);
}
