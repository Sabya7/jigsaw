package com.sabya.jigsaw.domain.service;

import com.sabya.jigsaw.domain.model.GameSession;
import com.sabya.jigsaw.repository.GameSessionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class StatisticsService {

    private final GameSessionRepository gameSessionRepository;

    public StatisticsService(GameSessionRepository gameSessionRepository) {
        this.gameSessionRepository = gameSessionRepository;
    }


    public long getCompletionCount(Long puzzleId) {
        List<GameSession> completedSessions = gameSessionRepository
                .findByPuzzleIdAndIsCompleted(puzzleId, true);
        return completedSessions.size();
    }


    public double getAverageCompletionTime(Long puzzleId) {
        List<GameSession> completedSessions = gameSessionRepository
                .findByPuzzleIdAndIsCompleted(puzzleId, true);

        if (completedSessions.isEmpty()) {
            return 0.0;
        }

        int totalTime = completedSessions.stream()
                .mapToInt(GameSession::getTimeElapsedSeconds)
                .sum();

        return (double) totalTime / completedSessions.size();
    }


    public PuzzleStats getPuzzleStats(Long puzzleId) {
        long completionCount = getCompletionCount(puzzleId);
        double averageTime = getAverageCompletionTime(puzzleId);

        return new PuzzleStats(puzzleId, completionCount, averageTime);
    }

    public record PuzzleStats(Long puzzleId, long completionCount, double averageCompletionTime) {
    }
}