package com.vegetablemart.backend.controller;

import com.vegetablemart.backend.dto.review.ReviewRequest;
import com.vegetablemart.backend.dto.review.ReviewResponse;
import com.vegetablemart.backend.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // Add Review
    @PostMapping
    public ResponseEntity<ReviewResponse> addReview(
            @RequestParam Long userId,
            @Valid @RequestBody ReviewRequest request) {

        ReviewResponse response =
                reviewService.addReview(userId, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get all reviews for a vegetable
    @GetMapping("/vegetable/{vegetableId}")
    public ResponseEntity<List<ReviewResponse>> getReviewsByVegetable(
            @PathVariable Long vegetableId) {

        return ResponseEntity.ok(
                reviewService.getReviewsByVegetable(vegetableId)
        );
    }

    // Get logged user's reviews
    @GetMapping("/my")
    public ResponseEntity<List<ReviewResponse>> getMyReviews(
            @RequestParam Long userId) {

        return ResponseEntity.ok(
                reviewService.getMyReviews(userId)
        );
    }

    // Get single review
    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponse> getReviewById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                reviewService.getReviewById(id)
        );
    }

    // Update own review
    @PutMapping("/{id}")
    public ResponseEntity<ReviewResponse> updateReview(
            @PathVariable Long id,
            @RequestParam Long userId,
            @Valid @RequestBody ReviewRequest request) {

        return ResponseEntity.ok(
                reviewService.updateReview(id, userId, request)
        );
    }

    // Delete own review
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteReview(
            @PathVariable Long id,
            @RequestParam Long userId) {

        reviewService.deleteReview(id, userId);

        return ResponseEntity.ok(
                "Review deleted successfully"
        );
    }
}