package eum.review.domain.application.exception;

import eum.review.global.exception.ReviewException;

public class ReviewNotFoundException extends ReviewException {
    public ReviewNotFoundException() {
        super("review를 찾을 수 없습니다.");
    }
}
