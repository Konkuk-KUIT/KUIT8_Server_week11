package com.kuit.baemin.dto.response;

import com.kuit.baemin.domain.review.Review;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ReviewRes {
    private Long id;
    private String nickname;
    private String restaurantName;
    private String content;
    private Integer rating;
    private LocalDateTime createdAt;

    public static ReviewRes from(Review review) {
        return ReviewRes.builder()
                .id(review.getId())
                .nickname(review.getMember().getNickname())
                .restaurantName(review.getRestaurant().getName())
                .content(review.getContent())
                .rating(review.getRating())
                .createdAt(review.getCreatedAt())
                .build();
    }
}
