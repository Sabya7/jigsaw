package com.sabya.jigsaw.repository;

import com.sabya.jigsaw.domain.model.PuzzlePiece;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PuzzlePieceRepository extends JpaRepository<PuzzlePiece, Long> {

    List<PuzzlePiece> findByPuzzleId(Long puzzleId);

    Optional<PuzzlePiece> findByPuzzleIdAndPieceIndex(Long puzzleId, Integer pieceIndex);
}
