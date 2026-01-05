package com.sabya.jigsaw.domain.service;

import com.sabya.jigsaw.domain.model.Puzzle;
import com.sabya.jigsaw.domain.valueobject.Difficulty;
import com.sabya.jigsaw.exception.PuzzleNotFoundException;
import com.sabya.jigsaw.repository.PuzzlePieceRepository;
import com.sabya.jigsaw.repository.PuzzleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PuzzleService {

    private final PuzzleRepository puzzleRepository;
    private final PuzzlePieceRepository puzzlePieceRepository;

    public PuzzleService(PuzzleRepository puzzleRepository,
                         PuzzlePieceRepository puzzlePieceRepository) {
        this.puzzleRepository = puzzleRepository;
        this.puzzlePieceRepository = puzzlePieceRepository;
    }

    public Puzzle getPuzzle(Long id) {
        return puzzleRepository.findById(id)
                .orElseThrow(() -> new PuzzleNotFoundException(id));
    }

    public List<Puzzle> getAllPuzzles() {
        return puzzleRepository.findAll();
    }

    public List<Puzzle> getPuzzlesByDifficulty(Difficulty difficulty) {
        return puzzleRepository.findByDifficulty(difficulty);
    }

    public void deletePuzzle(Long id) {
        puzzleRepository.deleteById(id);
    }

}
