package com.sabya.jigsaw.domain.model;

import com.sabya.jigsaw.domain.valueobject.Difficulty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "puzzles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class Puzzle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false, length = 500)
    private String imageUrl;

    @Column(length = 500)
    private String thumbnailUrl;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;

    @Column(nullable = false)
    private Integer pieceCount;

    @Column(length = 100)
    private String category;

    @OneToMany(mappedBy = "puzzle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PuzzlePiece> pieces = new ArrayList<>();

    @Column(nullable = false, updatable = false)
    @CreatedDate
    private LocalDateTime createdAt;

    @Column(nullable = false)
    @LastModifiedDate
    private LocalDateTime updatedAt;


    public boolean isComplete(List<PiecePlacement> placements) {
        if (placements == null || placements.isEmpty()) {
            return false;
        }

        long correctPlacements = placements.stream()
                .filter(PiecePlacement::getIsCorrect)
                .count();

        return correctPlacements == pieceCount;
    }

    public double getCompletionPercentage(List<PiecePlacement> placements) {
        if (placements == null || placements.isEmpty() || pieceCount == 0) {
            return 0.0;
        }

        long correctPlacements = placements.stream()
                .filter(PiecePlacement::getIsCorrect)
                .count();

        return (correctPlacements * 100.0) / pieceCount;
    }


}
