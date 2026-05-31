package eum.review.domain.application.dto.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.review.domain.entity.Review;

public record ReviewCreateResponse(
        @JsonProperty("review_id")
        Long reviewId
) {
    public static ReviewCreateResponse from(Review review) {
        return new ReviewCreateResponse(review.getId());
    }
}
