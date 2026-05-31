package eum.review.domain.adapter.controller;

import eum.review.domain.application.dto.request.ReviewRequest;
import eum.review.domain.application.dto.response.ReviewCreateResponse;
import eum.review.domain.application.dto.response.ReviewListResponse;
import eum.review.domain.application.usecase.CreateReviewUseCase;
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

    @PostMapping
    public ResponseEntity<ApiResponse<ReviewCreateResponse>> CreateReview(
            @RequestBody @Valid ReviewRequest request
    ) {
        String reviewerId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        ReviewCreateResponse response = createReviewUseCase.create(request, reviewerId);

        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(response));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<ReviewListResponse>> getReviews() {
        String userId = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        ReviewListResponse response = getReviewUseCase.get(userId);

        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PatchMapping("/{reviewId}")
    public ResponseEntity<Void> updateReview(
            @PathVariable Long reviewId,
            @RequestBody @Valid ReviewRequest request
    ) {
        updateReviewUseCase.update(request, reviewId);

        return ResponseEntity.noContent().build();
    }
}
