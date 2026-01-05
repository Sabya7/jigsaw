package com.sabya.jigsaw.repository;

import com.sabya.jigsaw.domain.model.PiecePlacement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PiecePlacementRepository extends JpaRepository<PiecePlacement, Long> {

    List<PiecePlacement> findBySessionId(Long sessionId);

    List<PiecePlacement> findBySessionIdAndIsCorrect(Long sessionId, Boolean isCorrect);

    long countBySessionIdAndIsCorrect(Long sessionId, Boolean isCorrect);

    Optional<PiecePlacement> findBySessionIdAndPieceId(Long sessionId, Long pieceId);
}