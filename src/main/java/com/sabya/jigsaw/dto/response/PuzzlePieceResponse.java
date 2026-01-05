package com.sabya.jigsaw.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PuzzlePieceResponse {
    private Long id;
    private Integer pieceIndex;
    private Integer correctX;
    private Integer correctY;
    private Boolean isEdge;
    private Boolean isCorner;
}

