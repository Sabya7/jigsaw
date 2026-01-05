package com.sabya.jigsaw.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PiecePlacementResponse {
    private Long id;
    private Long pieceId;
    private Integer currentX;
    private Integer currentY;
    private Integer rotation;
    private Boolean isCorrect;
    private LocalDateTime placedAt;
}

