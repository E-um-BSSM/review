package eum.review.domain.application.usecase;

import eum.review.domain.application.exception.ReviewNotFoundException;
import eum.review.domain.application.exception.UnauthorizedReviewException;
import eum.review.domain.application.repository.ReviewRepository;
import eum.review.domain.entity.Review;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DeleteReviewUseCase {

    private final ReviewRepository reviewRepository;

    @Transactional
    public void delete(Long reviewId, String userId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(ReviewNotFoundException::new);

        if (!review.getReviewerId().equals(userId)) {
            throw new UnauthorizedReviewException("자신의 후기만 삭제할 수 있습니다.");
        }

        reviewRepository.delete(review);
    }
}
