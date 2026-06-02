package eum.review.domain.application.usecase;

import eum.review.domain.application.dto.request.ReviewRequest;
import eum.review.domain.application.exception.ReviewNotFoundException;
import eum.review.domain.application.exception.TagNotFoundException;
import eum.review.domain.application.exception.UnauthorizedReviewException;
import eum.review.domain.application.repository.ReviewRepository;
import eum.review.domain.application.repository.TagRepository;
import eum.review.domain.entity.Review;
import eum.review.domain.entity.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateReviewUseCase {

    private final ReviewRepository reviewRepository;
    private final TagRepository tagRepository;

    @Transactional
    public void update(ReviewRequest request, Long reviewId, String userId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(ReviewNotFoundException::new);

        if (!review.getReviewerId().equals(userId)) {
            throw new UnauthorizedReviewException("자신의 후기만 수정할 수 있습니다.");
        }

        Tag tag = tagRepository.findById(request.tagId())
                .orElseThrow(TagNotFoundException::new);

        review.update(tag);
    }
}
