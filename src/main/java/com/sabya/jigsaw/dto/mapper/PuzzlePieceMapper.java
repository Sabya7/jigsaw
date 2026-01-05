package com.sabya.jigsaw.dto.mapper;

import com.sabya.jigsaw.domain.model.PuzzlePiece;
import com.sabya.jigsaw.dto.response.PuzzlePieceResponse;

public class PuzzlePieceMapper {
    
    public static PuzzlePieceResponse toResponse(PuzzlePiece piece) {
        if (piece == null) {
            return null;
        }
        
        return PuzzlePieceResponse.builder()
                .id(piece.getId())
                .pieceIndex(piece.getPieceIndex())
                .correctX(piece.getCorrectX())
                .correctY(piece.getCorrectY())
                .isEdge(piece.getIsEdge())
                .isCorner(piece.getIsCorner())
                .build();
    }
}

