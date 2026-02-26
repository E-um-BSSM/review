package eum.review.domain.application.usecase;

import eum.review.domain.application.dto.request.ReviewRequest;
import eum.review.domain.application.dto.response.ReviewCreateResponse;
import eum.review.domain.application.exception.TagNotFoundException;
import eum.review.domain.application.repository.ReviewRepository;
import eum.review.domain.application.repository.TagRepository;
import eum.review.domain.entity.Review;
import eum.review.domain.entity.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateReviewUseCase {

    private final ReviewRepository reviewRepository;
    private final TagRepository tagRepository;

    @Transactional
    public ReviewCreateResponse create(ReviewRequest request, String reviewerId) {
        Tag tag = tagRepository.findById(request.tagId())
                .orElseThrow(TagNotFoundException::new);

        Review review = request.toEntity(reviewerId, tag);
        reviewRepository.save(review);

        return ReviewCreateResponse.from(review);
    }
}
