package com.sabya.jigsaw.dto.mapper;

import com.sabya.jigsaw.domain.model.PiecePlacement;
import com.sabya.jigsaw.dto.response.PiecePlacementResponse;

public class PiecePlacementMapper {
    
    public static PiecePlacementResponse toResponse(PiecePlacement placement) {
        if (placement == null) {
            return null;
        }
        
        return PiecePlacementResponse.builder()
                .id(placement.getId())
                .pieceId(placement.getPiece() != null ? placement.getPiece().getId() : null)
                .currentX(placement.getCurrentX())
                .currentY(placement.getCurrentY())
                .rotation(placement.getRotation())
                .isCorrect(placement.getIsCorrect())
                .placedAt(placement.getPlacedAt())
                .build();
    }
}

