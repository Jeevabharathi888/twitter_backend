package com.practice.practice.repository;

import com.practice.practice.model.Twitter; // adjust package if needed
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessegeRepo extends JpaRepository<Twitter, Long> {
    List<Twitter> findAllByOrderBySentAtAsc();
    // Do NOT declare save(...) here for DTOs — use JpaRepository's save(entity).
}