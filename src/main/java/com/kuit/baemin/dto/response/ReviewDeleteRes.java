package com.kuit.baemin.dto.response;

import com.kuit.baemin.domain.review.Review;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ReviewDeleteRes {

    private Long reviewId;

    public static ReviewDeleteRes from(Review review) {
        return ReviewDeleteRes.builder()
                .reviewId(review.getId())
                .build();
    }
}