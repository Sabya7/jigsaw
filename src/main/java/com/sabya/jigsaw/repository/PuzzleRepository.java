package com.sabya.jigsaw.repository;

import com.sabya.jigsaw.domain.model.Puzzle;
import com.sabya.jigsaw.domain.valueobject.Difficulty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PuzzleRepository extends JpaRepository<Puzzle, Long> {

    List<Puzzle> findByDifficulty(Difficulty difficulty);

    List<Puzzle> findByCategory(String category);

    List<Puzzle> findByTitleContaining(String title);
}