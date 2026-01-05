package com.sabya.jigsaw.repository;

import com.sabya.jigsaw.domain.model.GameSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GameSessionRepository extends JpaRepository<GameSession, Long> {

    Optional<GameSession> findBySessionToken(String sessionToken);

    List<GameSession> findByPuzzleId(Long puzzleId);

    List<GameSession> findByIsCompleted(Boolean isCompleted);

    List<GameSession> findByPuzzleIdAndIsCompleted(Long puzzleId, Boolean isCompleted);
}