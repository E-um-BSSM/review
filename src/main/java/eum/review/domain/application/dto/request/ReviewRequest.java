package eum.review.domain.application.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import eum.review.domain.entity.Review;
import eum.review.domain.entity.Tag;

public record ReviewRequest(
        @JsonProperty("reviewer_name")
        String reviewerName,

        @JsonProperty("reviewee_id")
        String revieweeId,

        @JsonProperty("tag_id")
        Long tagId
) {
    public Review toEntity(String reviewerId, Tag tag) {
        return Review.builder()
                .reviewerId(reviewerId)
                .reviewerName(reviewerName)
                .revieweeId(revieweeId)
                .tag(tag)
                .build();
    }
}
