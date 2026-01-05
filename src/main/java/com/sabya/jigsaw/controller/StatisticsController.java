package com.sabya.jigsaw.controller;

import com.sabya.jigsaw.domain.service.StatisticsService;
import com.sabya.jigsaw.dto.response.PuzzleStatsResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/puzzles")
public class StatisticsController {
    
    private final StatisticsService statisticsService;
    
    public StatisticsController(StatisticsService statisticsService) {
        this.statisticsService = statisticsService;
    }
    
    @GetMapping("/{id}/stats")
    public ResponseEntity<PuzzleStatsResponse> getPuzzleStats(@PathVariable Long id) {
        StatisticsService.PuzzleStats stats = statisticsService.getPuzzleStats(id);
        PuzzleStatsResponse response = new PuzzleStatsResponse(
                stats.puzzleId(),
                stats.completionCount(),
                stats.averageCompletionTime()
        );
        return ResponseEntity.ok(response);
    }
}

