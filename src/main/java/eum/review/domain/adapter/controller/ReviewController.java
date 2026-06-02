package eum.review.domain.adapter.controller;

import eum.review.domain.application.dto.request.ReviewRequest;
import eum.review.domain.application.dto.response.ReviewCreateResponse;
import eum.review.domain.application.dto.response.ReviewListResponse;
import eum.review.domain.application.usecase.CreateReviewUseCase;
import eum.review.domain.application.usecase.DeleteReviewUseCase;
import eum.review.domain.application.usecase.GetReviewUseCase;
import eum.review.domain.application.usecase.UpdateReviewUseCase;
import eum.review.global.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/reviews")
public class ReviewController {

    private final CreateReviewUseCase createReviewUseCase;
    private final GetReviewUseCase getReviewUseCase;
    private final UpdateReviewUseCase updateReviewUseCase;
    private final DeleteReviewUseCase deleteReviewUseCase;

    @PostMapping
    public ResponseEntity<ApiResponse<ReviewCreateResponse>> createReview(
            @RequestBody @Valid ReviewRequest request
    ) {
        String reviewerId = userId();
        ReviewCreateResponse response = createReviewUseCase.create(request, reviewerId);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<ReviewListResponse>> getReviews() {
        ReviewListResponse response = getReviewUseCase.get(userId());
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PatchMapping("/{reviewId}")
    public ResponseEntity<Void> updateReview(
            @PathVariable Long reviewId,
            @RequestBody @Valid ReviewRequest request
    ) {
        updateReviewUseCase.update(request, reviewId, userId());
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long reviewId) {
        deleteReviewUseCase.delete(reviewId, userId());
        return ResponseEntity.noContent().build();
    }

    private String userId() {
        return (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }
}
