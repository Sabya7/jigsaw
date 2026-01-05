package com.sabya.jigsaw.dto.mapper;

import com.sabya.jigsaw.domain.model.GameSession;
import com.sabya.jigsaw.dto.response.GameSessionResponse;

public class GameSessionMapper {
    
    public static GameSessionResponse toResponse(GameSession session) {
        if (session == null) {
            return null;
        }
        
        return GameSessionResponse.builder()
                .id(session.getId())
                .puzzleId(session.getPuzzle() != null ? session.getPuzzle().getId() : null)
                .sessionToken(session.getSessionToken())
                .startedAt(session.getStartedAt())
                .completedAt(session.getCompletedAt())
                .timeElapsedSeconds(session.getTimeElapsedSeconds())
                .piecesPlaced(session.getPiecesPlaced())
                .isCompleted(session.getIsCompleted())
                .progressPercentage(session.getProgressPercentage())
                .createdAt(session.getCreatedAt())
                .updatedAt(session.getUpdatedAt())
                .build();
    }
}

