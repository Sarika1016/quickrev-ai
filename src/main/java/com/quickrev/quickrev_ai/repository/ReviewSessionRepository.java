package com.quickrev.quickrev_ai.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.quickrev.quickrev_ai.model.ReviewSession;

public interface ReviewSessionRepository extends JpaRepository<ReviewSession, Long> {
    List<ReviewSession> findByUserId(Long userId);
}