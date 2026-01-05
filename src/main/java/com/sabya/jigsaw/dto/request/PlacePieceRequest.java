package com.sabya.jigsaw.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PlacePieceRequest {
    

    
    @NotNull(message = "X position is required")
    private Integer x;
    
    @NotNull(message = "Y position is required")
    private Integer y;
    
    private Integer rotation;
}

