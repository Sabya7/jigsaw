package com.sabya.jigsaw.controller;

import com.sabya.jigsaw.domain.model.Puzzle;
import com.sabya.jigsaw.domain.service.PuzzleService;
import com.sabya.jigsaw.domain.valueobject.Difficulty;
import com.sabya.jigsaw.dto.mapper.PuzzleMapper;
import com.sabya.jigsaw.dto.request.CreatePuzzleRequest;
import com.sabya.jigsaw.dto.response.PuzzleResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/puzzles")
public class PuzzleController {
    
    private final PuzzleService puzzleService;
    
    public PuzzleController(PuzzleService puzzleService) {
        this.puzzleService = puzzleService;
    }
    
    @GetMapping
    public ResponseEntity<List<PuzzleResponse>> getAllPuzzles() {
        List<Puzzle> puzzles = puzzleService.getAllPuzzles();
        List<PuzzleResponse> responses = puzzles.stream()
                .map(PuzzleMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<PuzzleResponse> getPuzzle(@PathVariable Long id) {
        Puzzle puzzle = puzzleService.getPuzzle(id);
        return ResponseEntity.ok(PuzzleMapper.toResponse(puzzle));
    }
    
    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<List<PuzzleResponse>> getPuzzlesByDifficulty(@PathVariable Difficulty difficulty) {
        List<Puzzle> puzzles = puzzleService.getPuzzlesByDifficulty(difficulty);
        List<PuzzleResponse> responses = puzzles.stream()
                .map(PuzzleMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }
    
    @PostMapping
    public ResponseEntity<PuzzleResponse> createPuzzle(@Valid @RequestBody CreatePuzzleRequest request) {


        Puzzle puzzle = PuzzleMapper.toEntity(request);
        puzzle.setImageUrl("");
        puzzle.setThumbnailUrl("");
        


        PuzzleResponse response = PuzzleMapper.toResponse(puzzle);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePuzzle(@PathVariable Long id) {
        puzzleService.deletePuzzle(id);
        return ResponseEntity.noContent().build();
    }
}

