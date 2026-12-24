package com.vegetablemart.backend.service;

import com.vegetablemart.backend.dto.review.ReviewRequest;
import com.vegetablemart.backend.dto.review.ReviewResponse;
import com.vegetablemart.backend.entity.Review;
import com.vegetablemart.backend.entity.User;
import com.vegetablemart.backend.entity.Vegetable;
import com.vegetablemart.backend.repository.ReviewRepository;
import com.vegetablemart.backend.repository.UserRepository;
import com.vegetablemart.backend.repository.VegetableRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final VegetableRepository vegetableRepository;

    @Override
    @Transactional
    public ReviewResponse addReview(Long userId, ReviewRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with ID: " + userId));

        Vegetable vegetable = vegetableRepository.findById(request.getVegetableId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vegetable not found with ID: " + request.getVegetableId()));

        if (reviewRepository.existsByUserIdAndVegetableId(
                userId, request.getVegetableId())) {

            throw new RuntimeException(
                    "You have already reviewed this vegetable");
        }

        Review review = Review.builder()
                .user(user)
                .vegetable(vegetable)
                .rating(request.getRating())
                .comment(request.getComment())
                .build();

        Review savedReview = reviewRepository.save(review);

        return mapToResponse(savedReview);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewResponse> getReviewsByVegetable(Long vegetableId) {

        if (!vegetableRepository.existsById(vegetableId)) {
            throw new RuntimeException(
                    "Vegetable not found with ID: " + vegetableId);
        }

        return reviewRepository.findByVegetableId(vegetableId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewResponse> getMyReviews(Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new RuntimeException(
                    "User not found with ID: " + userId);
        }

        return reviewRepository.findByUserId(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ReviewResponse getReviewById(Long id) {

        Review review = reviewRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Review not found with ID: " + id));

        return mapToResponse(review);
    }

    @Override
    @Transactional
    public ReviewResponse updateReview(
            Long id,
            Long userId,
            ReviewRequest request) {

        Review review = reviewRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Review not found or you are not authorized to update it"));

        review.setRating(request.getRating());
        review.setComment(request.getComment());

        Review updatedReview = reviewRepository.save(review);

        return mapToResponse(updatedReview);
    }

    @Override
    @Transactional
    public void deleteReview(Long id, Long userId) {

        Review review = reviewRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Review not found or you are not authorized to delete it"));

        reviewRepository.delete(review);
    }

    private ReviewResponse mapToResponse(Review review) {

        return ReviewResponse.builder()
                .id(review.getId())

                .userId(review.getUser().getId())
                .userName(review.getUser().getName())

                .vegetableId(review.getVegetable().getId())
                .vegetableName(review.getVegetable().getName())

                .rating(review.getRating())
                .comment(review.getComment())

                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())

                .build();
    }
}