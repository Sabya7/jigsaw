package com.sabya.jigsaw.dto.response;

import com.sabya.jigsaw.domain.valueobject.Difficulty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PuzzleResponse {
    private Long id;
    private String title;
    private String description;
    private String imageUrl;
    private String thumbnailUrl;
    private Difficulty difficulty;
    private Integer pieceCount;
    private String category;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

