package com.reviewms.reviews;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {

	List<Review> findReviewByCompanyId(Long CompanyId);

	Optional<Review> findByIdAndCompanyId(Long reviewId, Long companyId);

}
