package com.quickrev.quickrev_ai.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.quickrev.quickrev_ai.model.Flashcard;

public interface FlashcardRepository extends JpaRepository<Flashcard, Long> {
    List<Flashcard> findByDeckId(Long deckId);

    @Query("SELECT f FROM Flashcard f WHERE f.deck.user.id = :userId " +
           "AND (f.dueDate IS NULL OR f.dueDate <= :now)")
    List<Flashcard> findDueCards(Long userId, LocalDateTime now);
}