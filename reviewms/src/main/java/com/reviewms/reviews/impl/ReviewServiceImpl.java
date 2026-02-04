package com.reviewms.reviews.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;


import com.reviewms.reviews.Review;
import com.reviewms.reviews.ReviewRepository;
import com.reviewms.reviews.ReviewService;

@Service
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewServiceImpl(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;

    }

    @Override
    public List<Review> getAllReviewByCompanyId(Long companyId) {
        return reviewRepository.findReviewByCompanyId(companyId);
    }

    @Override
    public boolean addReview(Long companyId, Review review) {
        if (companyId != null && review != null) {
            review.setCompanyId(companyId);
            reviewRepository.save(review);
            return true;
        }
        return false;
    }

//    @Override
//    public Review getReviewByCompanyIdAndReviewId(Long companyId, Long reviewId) {
//        return reviewRepository.findByIdAndCompanyId(reviewId, companyId).orElse(null);
 //   }

    @Override
    public Review getReviewByReviewId(Long reviewId) {
        return reviewRepository.findById(reviewId).orElse(null);
    }

    @Override
    public boolean updateReviewByReviewId(Review updatedReview, Long reviewId) {
        Review existingReview = reviewRepository.findById(reviewId).orElse(null);
        if (existingReview != null) {

            if (updatedReview.getTitle() != null) {
                existingReview.setTitle(updatedReview.getTitle());
            }
            if (updatedReview.getDescription() != null) {
                existingReview.setDescription(updatedReview.getDescription());
            }
            if (updatedReview.getRating() != 0) {
                existingReview.setRating(updatedReview.getRating());
            }

            reviewRepository.save(existingReview);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteReviewByReviewId(Long reviewId) {
        Optional<Review> reviewOpt = reviewRepository.findById(reviewId);
        if (reviewOpt.isPresent()) {
            reviewRepository.deleteById(reviewId);
            return true;
        }
        return false;
    }
}
