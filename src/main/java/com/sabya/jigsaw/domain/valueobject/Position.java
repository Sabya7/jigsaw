package com.sabya.jigsaw.domain.valueobject;

public record Position(int x, int y) {
    public double distanceTo(Position other) {
        double deltaX = x - other.x;
        double deltaY = y - other.y;
        return Math.sqrt(Math.pow(deltaX, 2) + Math.pow(deltaY, 2));
    }
}