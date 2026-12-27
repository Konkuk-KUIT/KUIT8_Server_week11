package com.kuit.baemin.dto.response;

import com.kuit.baemin.domain.review.Review;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ReviewRes {

    private Long reviewId;
    private Long restaurantId;
    private Long memberId;
    private String nickname;
    private Integer rating;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public static ReviewRes from(Review review) {
        return ReviewRes.builder()
                .reviewId(review.getId())
                .restaurantId(review.getRestaurant().getId())
                .memberId(review.getMember().getId())
                .nickname(review.getMember().getNickname())
                .rating(review.getRating())
                .content(review.getContent())
                .createdAt(review.getCreatedAt())
                .updatedAt(review.getUpdatedAt())
                .build();
    }
}