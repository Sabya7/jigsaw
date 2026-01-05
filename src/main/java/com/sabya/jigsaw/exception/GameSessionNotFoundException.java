package com.sabya.jigsaw.exception;

public class GameSessionNotFoundException extends RuntimeException {
    
    public GameSessionNotFoundException(String message) {
        super(message);
    }
    
    public GameSessionNotFoundException(Long id) {
        super("Game session not found with id: " + id);
    }
}

