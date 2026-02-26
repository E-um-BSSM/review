package eum.review.domain.application.usecase;

import eum.review.domain.application.dto.response.ReviewListResponse;
import eum.review.domain.application.dto.response.ReviewSearchResponse;
import eum.review.domain.application.repository.ReviewRepository;
import eum.review.domain.application.repository.TagRepository;
import eum.review.domain.entity.Review;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GetReviewUseCase {

    private final ReviewRepository reviewRepository;
    private final TagRepository tagRepository;

    @Transactional(readOnly = true)
    public ReviewListResponse get(String userId) {
        List<Review> reviews = reviewRepository.findByRevieweeId(userId);
        List<ReviewSearchResponse> reviewList = reviews.stream().map(ReviewSearchResponse::from).toList();
        ReviewListResponse reviewListResponse = new ReviewListResponse(reviewList);
        return reviewListResponse;
    }
}
