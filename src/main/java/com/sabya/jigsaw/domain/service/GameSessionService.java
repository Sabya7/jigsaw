package com.sabya.jigsaw.domain.service;

import com.sabya.jigsaw.domain.model.GameSession;
import com.sabya.jigsaw.domain.model.PiecePlacement;
import com.sabya.jigsaw.domain.model.Puzzle;
import com.sabya.jigsaw.domain.model.PuzzlePiece;
import com.sabya.jigsaw.domain.valueobject.Position;
import com.sabya.jigsaw.exception.GameSessionNotFoundException;
import com.sabya.jigsaw.exception.PuzzleNotFoundException;
import com.sabya.jigsaw.repository.GameSessionRepository;
import com.sabya.jigsaw.repository.PiecePlacementRepository;
import com.sabya.jigsaw.repository.PuzzlePieceRepository;
import com.sabya.jigsaw.repository.PuzzleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional
public class GameSessionService {

    private final GameSessionRepository gameSessionRepository;
    private final PuzzleRepository puzzleRepository;
    private final PuzzlePieceRepository puzzlePieceRepository;
    private final PiecePlacementRepository piecePlacementRepository;
    private final PieceMatchingService pieceMatchingService;
    private final CompletionDetector completionDetector;

    public GameSessionService(
            GameSessionRepository gameSessionRepository,
            PuzzleRepository puzzleRepository,
            PuzzlePieceRepository puzzlePieceRepository,
            PiecePlacementRepository piecePlacementRepository,
            PieceMatchingService pieceMatchingService,
            CompletionDetector completionDetector) {
        this.gameSessionRepository = gameSessionRepository;
        this.puzzleRepository = puzzleRepository;
        this.puzzlePieceRepository = puzzlePieceRepository;
        this.piecePlacementRepository = piecePlacementRepository;
        this.pieceMatchingService = pieceMatchingService;
        this.completionDetector = completionDetector;
    }

    public GameSession startGame(Long puzzleId, String sessionToken) {
        Puzzle puzzle = puzzleRepository.findById(puzzleId)
                .orElseThrow(() -> new PuzzleNotFoundException(puzzleId));

        GameSession session = new GameSession();
        session.setPuzzle(puzzle);
        session.setSessionToken(sessionToken);
        session.setStartedAt(LocalDateTime.now());
        session.setIsCompleted(false);
        session.setPiecesPlaced(0);
        session.setTimeElapsedSeconds(0);

        return gameSessionRepository.save(session);
    }

    public GameSession getSession(Long sessionId) {
        return gameSessionRepository.findById(sessionId)
                .orElseThrow(() -> new GameSessionNotFoundException(sessionId));
    }

    public void deleteSession(Long sessionId) {
        gameSessionRepository.deleteById(sessionId);
    }

    public PiecePlacement placePiece(Long sessionId, Long pieceId, Position position, Integer rotation) {
        GameSession session = getSession(sessionId);

        PuzzlePiece piece = puzzlePieceRepository.findById(pieceId)
                .orElseThrow(() -> new RuntimeException("Puzzle piece not found with id: " + pieceId));

        boolean isCorrect = pieceMatchingService.isCorrectPlacement(piece, position, 10.0);

        Optional<PiecePlacement> existingPlacement = piecePlacementRepository
                .findBySessionIdAndPieceId(sessionId, pieceId);

        PiecePlacement placement;
        if (existingPlacement.isPresent()) {
            placement = existingPlacement.get();
        } else {
            placement = new PiecePlacement();
            placement.setSession(session);
            placement.setPiece(piece);
        }

        placement.setCurrentX(position.x());
        placement.setCurrentY(position.y());
        placement.setRotation(rotation != null ? rotation : 0);
        placement.setIsCorrect(isCorrect);

        placement = piecePlacementRepository.save(placement);

        session.updateProgress();

        completionDetector.checkCompletion(session);

        gameSessionRepository.save(session);

        return placement;
    }

    public GameSession saveSession(GameSession session) {
        session.updateProgress();
        return gameSessionRepository.save(session);
    }

}