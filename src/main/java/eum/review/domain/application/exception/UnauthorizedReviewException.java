package eum.review.domain.application.exception;

import eum.review.global.exception.ReviewException;

public class UnauthorizedReviewException extends ReviewException {
    public UnauthorizedReviewException(String message) {
        super(message);
    }
}
