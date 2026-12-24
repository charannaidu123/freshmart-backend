package com.vegetablemart.backend.service;

import com.vegetablemart.backend.dto.review.ReviewRequest;
import com.vegetablemart.backend.dto.review.ReviewResponse;

import java.util.List;

public interface ReviewService {

    ReviewResponse addReview(Long userId, ReviewRequest request);

    List<ReviewResponse> getReviewsByVegetable(Long vegetableId);

    List<ReviewResponse> getMyReviews(Long userId);

    ReviewResponse getReviewById(Long id);

    ReviewResponse updateReview(Long id, Long userId, ReviewRequest request);

    void deleteReview(Long id, Long userId);
}