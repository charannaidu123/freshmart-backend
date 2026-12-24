package com.vegetablemart.backend.repository;

import com.vegetablemart.backend.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByVegetableId(Long vegetableId);

    List<Review> findByUserId(Long userId);

    Optional<Review> findByIdAndUserId(Long id, Long userId);

    boolean existsByUserIdAndVegetableId(Long userId, Long vegetableId);
}