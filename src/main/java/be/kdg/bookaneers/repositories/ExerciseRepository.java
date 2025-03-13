package be.kdg.bookaneers.repositories;

import be.kdg.bookaneers.domain.Exercise;
import be.kdg.bookaneers.domain.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ExerciseRepository extends JpaRepository<Exercise, UUID> {
    @Query("""
    SELECT e
    FROM Exercise e
    LEFT JOIN FETCH e.letters
    """)
    List<Exercise> findAllWithLetters();

    @Query("""
    SELECT e
    FROM Exercise e
    LEFT JOIN FETCH e.letters
    WHERE e.game = :game
    """)
    List<Exercise> findByGameWithLetters(Game game);
}
