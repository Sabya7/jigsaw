package com.sabya.jigsaw.domain.service;

import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

@Service
public class ImageProcessingService {


    public List<PieceData> generatePieces(BufferedImage image, int rows, int cols) {
        List<PieceData> pieces = new ArrayList<>();

        int imageWidth = image.getWidth();
        int imageHeight = image.getHeight();
        int pieceWidth = imageWidth / cols;
        int pieceHeight = imageHeight / rows;

        int pieceIndex = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                int correctX = col * pieceWidth;
                int correctY = row * pieceHeight;

                boolean isEdge = (row == 0 || row == rows - 1 || col == 0 || col == cols - 1);
                boolean isCorner = (row == 0 && col == 0) ||
                        (row == 0 && col == cols - 1) ||
                        (row == rows - 1 && col == 0) ||
                        (row == rows - 1 && col == cols - 1);

                pieces.add(new PieceData(pieceIndex, correctX, correctY, isEdge, isCorner));
                pieceIndex++;
            }
        }

        return pieces;
    }


    public record PieceData(int pieceIndex, int correctX, int correctY, boolean isEdge, boolean isCorner) {
    }
}