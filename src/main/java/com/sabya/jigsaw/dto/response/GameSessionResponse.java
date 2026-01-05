package com.sabya.jigsaw.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class GameSessionResponse {
    private Long id;
    private Long puzzleId;
    private String sessionToken;
    private LocalDateTime startedAt;
    private LocalDateTime completedAt;
    private Integer timeElapsedSeconds;
    private Integer piecesPlaced;
    private Boolean isCompleted;
    private Double progressPercentage;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

