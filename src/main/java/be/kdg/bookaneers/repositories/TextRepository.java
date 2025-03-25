package be.kdg.bookaneers.repositories;

import be.kdg.bookaneers.domain.Text;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface TextRepository extends JpaRepository<Text, UUID> {
    @Query("""
    SELECT t
    FROM Game g
    LEFT JOIN g.text t
    LEFT JOIN g.teams tm
    WHERE g.id = :gameId
    """)
    Optional<Text> findByGameId(UUID gameId);

    Optional<Text> findByTitle(String title);

    @Query("SELECT t FROM Text t ORDER BY t.createdAt")
    List<Text> findAllOrdered();
}
