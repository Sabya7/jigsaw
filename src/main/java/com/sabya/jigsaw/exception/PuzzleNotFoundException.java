package com.sabya.jigsaw.exception;

public class PuzzleNotFoundException extends RuntimeException {
    
    public PuzzleNotFoundException(String message) {
        super(message);
    }
    
    public PuzzleNotFoundException(Long id) {
        super("Puzzle not found with id: " + id);
    }
}

