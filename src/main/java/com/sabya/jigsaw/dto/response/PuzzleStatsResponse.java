package com.sabya.jigsaw.dto.response;

public record PuzzleStatsResponse(
    Long puzzleId,
    long completionCount,
    double averageCompletionTime
) {}

