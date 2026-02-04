package com.reviewms.reviews;

import java.util.List;

public interface ReviewService {

	List<Review> getAllReviewByCompanyId(Long companyId);
	boolean addReview(Long companyId, Review review);
	Review getReviewByReviewId(Long reviewId);
	boolean updateReviewByReviewId(Review review,Long reviewId);
	boolean deleteReviewByReviewId(Long reviewId);
	//Review getReviewByCompanyIdAndReviewId(Long companyId, Long reviewId);
}
