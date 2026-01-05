package com.sabya.jigsaw.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StartGameRequest {
    
    @NotNull(message = "Puzzle ID is required")
    private Long puzzleId;
    
    private String sessionToken;
}

