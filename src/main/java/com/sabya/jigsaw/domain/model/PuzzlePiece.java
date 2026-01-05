package com.sabya.jigsaw.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "puzzle_pieces")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PuzzlePiece {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "puzzle_id", nullable = false)
    private Puzzle puzzle;

    @Column(nullable = false)
    private Integer pieceIndex;

    @Column(nullable = false)
    private Integer correctX;

    @Column(nullable = false)
    private Integer correctY;

    @Column(nullable = false)
    private Boolean isEdge = false;

    @Column(nullable = false)
    private Boolean isCorner = false;
}
