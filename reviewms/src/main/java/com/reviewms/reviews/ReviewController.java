package com.reviewms.reviews;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/reviews")
public class ReviewController {

	private final ReviewService reviewService;
	
	public ReviewController(ReviewService reviewService) {
		this.reviewService=reviewService;
	}
	
	@GetMapping
	public ResponseEntity<List<Review>> getAllReviews(@RequestParam long companyId){
		return ResponseEntity.status(HttpStatus.OK).body(reviewService.getAllReviewByCompanyId(companyId));
	}
	
	@PostMapping
	public ResponseEntity<String> addReview(@RequestParam Long companyId, @RequestBody Review review){
		boolean add = reviewService.addReview(companyId, review);
		if(add) {
			return ResponseEntity.status(HttpStatus.CREATED).body("Review Addedd Successfully!!");
		}
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Review is not Saved...Company doesn't exist");
	}
	
	@GetMapping("/{reviewId}")
	public ResponseEntity<Review> fetchReviewById(
	        @PathVariable Long reviewId) {

	    Review review = reviewService.getReviewByReviewId(reviewId);

	    if (review != null) {
	        return ResponseEntity.status(HttpStatus.OK).body(review);
	    }
	    return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	}

	
	@PutMapping("/{reviewId}")
	public ResponseEntity<String> updateReviewByReviewId(@PathVariable Long reviewId, @RequestBody Review review){
		boolean updated = reviewService.updateReviewByReviewId(review, reviewId);
		if(updated) {
			return ResponseEntity.status(HttpStatus.OK).body("Details has been updated");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("There is no Review with the Id: "+reviewId);
	}
	
	@DeleteMapping("/{reviewId}")
	public ResponseEntity<String> deleteReviewByReviewId(@PathVariable Long reviewId){
		boolean deleted = reviewService.deleteReviewByReviewId(reviewId);
		if(deleted) {
			return ResponseEntity.status(HttpStatus.OK).body("Review has been deleted Successfully!!");
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("There is no Company with the Id: "+reviewId);
	}
	
}
