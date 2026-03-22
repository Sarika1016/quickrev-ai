package com.quickrev.quickrev_ai.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickrev.quickrev_ai.model.Deck;

public interface DeckRepository extends JpaRepository<Deck, Long> {
    List<Deck> findByUserId(Long userId);
}