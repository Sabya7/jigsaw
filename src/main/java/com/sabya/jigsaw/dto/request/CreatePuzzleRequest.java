package com.sabya.jigsaw.dto.request;

import com.sabya.jigsaw.domain.valueobject.Difficulty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePuzzleRequest {
    
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    
    @NotNull(message = "Difficulty is required")
    private Difficulty difficulty;
    
    @NotNull(message = "Piece count is required")
    @Min(value = 1, message = "Piece count must be at least 1")
    private Integer pieceCount;
    
    private String category;
}

