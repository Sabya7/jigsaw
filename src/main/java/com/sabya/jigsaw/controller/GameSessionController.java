package com.sabya.jigsaw.controller;

import com.sabya.jigsaw.domain.model.GameSession;
import com.sabya.jigsaw.domain.model.PiecePlacement;
import com.sabya.jigsaw.domain.service.GameSessionService;
import com.sabya.jigsaw.domain.valueobject.Position;
import com.sabya.jigsaw.dto.mapper.GameSessionMapper;
import com.sabya.jigsaw.dto.mapper.PiecePlacementMapper;
import com.sabya.jigsaw.dto.request.PlacePieceRequest;
import com.sabya.jigsaw.dto.request.StartGameRequest;
import com.sabya.jigsaw.dto.response.GameSessionResponse;
import com.sabya.jigsaw.dto.response.PiecePlacementResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sessions")
public class GameSessionController {
    
    private final GameSessionService gameSessionService;
    
    public GameSessionController(GameSessionService gameSessionService) {
        this.gameSessionService = gameSessionService;
    }
    
    @PostMapping
    public ResponseEntity<GameSessionResponse> startGame(@Valid @RequestBody StartGameRequest request) {
        GameSession session = gameSessionService.startGame(
                request.getPuzzleId(),
                request.getSessionToken()
        );
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(GameSessionMapper.toResponse(session));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<GameSessionResponse> getSession(@PathVariable Long id) {
        GameSession session = gameSessionService.getSession(id);
        return ResponseEntity.ok(GameSessionMapper.toResponse(session));
    }
    
    @PutMapping("/{sessionId}/pieces/{pieceId}")
    public ResponseEntity<PiecePlacementResponse> placePiece(
            @PathVariable Long sessionId,
            @PathVariable Long pieceId,
            @Valid @RequestBody PlacePieceRequest request) {
        
        Position position = new Position(request.getX(), request.getY());
        PiecePlacement placement = gameSessionService.placePiece(
                sessionId,
                pieceId,
                position,
                request.getRotation()
        );
        
        return ResponseEntity.ok(PiecePlacementMapper.toResponse(placement));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<GameSessionResponse> saveSession(
            @PathVariable Long id,
            @Valid @RequestBody GameSessionResponse request) {
        GameSession session = gameSessionService.getSession(id);

        GameSession savedSession = gameSessionService.saveSession(session);
        return ResponseEntity.ok(GameSessionMapper.toResponse(savedSession));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSession(@PathVariable Long id) {
        gameSessionService.deleteSession(id);
        return ResponseEntity.noContent().build();
    }
}

