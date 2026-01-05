package com.sabya.jigsaw.domain.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "piece_placements",
        uniqueConstraints = @UniqueConstraint(columnNames = {"session_id", "piece_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class PiecePlacement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "session_id", nullable = false)
    private GameSession session;

    @ManyToOne
    @JoinColumn(name = "piece_id", nullable = false)
    private PuzzlePiece piece;

    @Column
    private Integer currentX;

    @Column
    private Integer currentY;

    @Column(nullable = false)
    private Integer rotation = 0;

    @Column(nullable = false)
    private Boolean isCorrect = false;

    @Column
    @CreatedDate
    private LocalDateTime placedAt;
}
