package com.example.test.service;

import com.example.test.dto.request.ReviewRequest;
import com.example.test.dto.response.ReviewOverall;
import com.example.test.dto.response.ReviewResponse;
import com.example.test.model.Product;
import com.example.test.model.Review;
import com.example.test.model.User;
import org.springframework.data.domain.Slice;

public interface IReviewService {
    public ReviewResponse createReview(ReviewRequest request, String username);

    public Review getSingleReview(Long id);

    public ReviewOverall getOverallReviewForProduct(Long productId);

    public boolean existReviewByUserAndProduct(User user, Product product);

    public ReviewResponse getByUserAndProduct(String username, Long productId);

    public Slice<ReviewResponse> getByProductAndRating(
            Long productId, Integer rating, Integer number, Integer size
    );

    public ReviewResponse updateReview(Long id, ReviewRequest request, String username);

    public void deleteReview(Long id);
}
