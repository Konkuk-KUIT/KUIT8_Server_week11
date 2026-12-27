package com.kuit.baemin.dto.response;

import com.kuit.baemin.domain.review.Review;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ReviewUpdateRes {

    private Long reviewId;
    private Integer rating;
    private String content;
    private LocalDateTime updatedAt;

    public static ReviewUpdateRes from(Review review) {
        return ReviewUpdateRes.builder()
                .reviewId(review.getId())
                .rating(review.getRating())
                .content(review.getContent())
                .updatedAt(review.getUpdatedAt())
                .build();
    }
}