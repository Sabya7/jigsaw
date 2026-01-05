package com.sabya.jigsaw.domain.service;

import com.sabya.jigsaw.domain.model.PuzzlePiece;
import com.sabya.jigsaw.domain.valueobject.Position;
import org.springframework.stereotype.Service;

@Service
public class PieceMatchingService {

    public boolean isCorrectPlacement(PuzzlePiece piece, Position targetPosition, double tolerance) {
        Position correctPosition = new Position(piece.getCorrectX(), piece.getCorrectY());

        double distance = correctPosition.distanceTo(targetPosition);

        return distance <= tolerance;
    }


    public double calculateDistance(Position pos1, Position pos2) {
        return pos1.distanceTo(pos2);
    }
}