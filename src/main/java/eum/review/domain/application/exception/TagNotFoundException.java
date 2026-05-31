package eum.review.domain.application.exception;

import eum.review.global.exception.ReviewException;

public class TagNotFoundException extends ReviewException {
    public TagNotFoundException() {
        super("tag를 찾을 수 없습니다.");
    }
}
