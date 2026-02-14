package eum.review.domain.application.dto.response;

import java.util.List;

public record ReviewListResponse(
        List<ReviewSearchResponse> reviews
) {
    public static ReviewListResponse of(List<ReviewSearchResponse> responses) {
        return new ReviewListResponse(responses);
    }
}