package com.sabya.jigsaw.domain.service;

import com.sabya.jigsaw.domain.model.GameSession;
import com.sabya.jigsaw.domain.model.PiecePlacement;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompletionDetector {

    public boolean checkCompletion(GameSession session) {
        if (session == null || session.getPuzzle() == null) {
            return false;
        }

        List<PiecePlacement> placements = session.getPlacements();

        if (placements == null || placements.isEmpty()) {
            return false;
        }

        long correctPlacements = placements.stream()
                .filter(PiecePlacement::getIsCorrect)
                .count();

        int totalPieces = session.getPuzzle().getPieceCount();

        boolean isComplete = correctPlacements == totalPieces;

        if (isComplete && !session.getIsCompleted()) {
            session.markCompleted();
            session.updateProgress();
        }

        return isComplete;
    }
}