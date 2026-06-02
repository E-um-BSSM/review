package eum.review.domain.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.review.domain.entity.Review;

import java.time.LocalDateTime;

public record ReviewSearchResponse(
        String tag,

        @JsonProperty("created_at")
        LocalDateTime createdAt,

        @JsonProperty("updated_at")
        LocalDateTime updatedAt,

        @JsonProperty("reviewer_name")
        String reviewerName,

        @JsonProperty("review_id")
        Long reviewId
) {
    public static ReviewSearchResponse from(Review review) {
        return new ReviewSearchResponse(
                review.getTag() != null ? review.getTag().getName() : null,
                review.getCreatedAt(),
                review.getUpdatedAt(),
                review.getReviewerName(),
                review.getId()
        );
    }
}