package com.sabya.jigsaw.dto.mapper;

import com.sabya.jigsaw.domain.model.Puzzle;
import com.sabya.jigsaw.dto.request.CreatePuzzleRequest;
import com.sabya.jigsaw.dto.response.PuzzleResponse;

public class PuzzleMapper {
    
    public static PuzzleResponse toResponse(Puzzle puzzle) {
        if (puzzle == null) {
            return null;
        }
        
        return PuzzleResponse.builder()
                .id(puzzle.getId())
                .title(puzzle.getTitle())
                .description(puzzle.getDescription())
                .imageUrl(puzzle.getImageUrl())
                .thumbnailUrl(puzzle.getThumbnailUrl())
                .difficulty(puzzle.getDifficulty())
                .pieceCount(puzzle.getPieceCount())
                .category(puzzle.getCategory())
                .createdAt(puzzle.getCreatedAt())
                .updatedAt(puzzle.getUpdatedAt())
                .build();
    }
    
    public static Puzzle toEntity(CreatePuzzleRequest request) {
        if (request == null) {
            return null;
        }
        
        Puzzle puzzle = new Puzzle();
        puzzle.setTitle(request.getTitle());
        puzzle.setDescription(request.getDescription());
        puzzle.setDifficulty(request.getDifficulty());
        puzzle.setPieceCount(request.getPieceCount());
        puzzle.setCategory(request.getCategory());

        
        return puzzle;
    }
}

