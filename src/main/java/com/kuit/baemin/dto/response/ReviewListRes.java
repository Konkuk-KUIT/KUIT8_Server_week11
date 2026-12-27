package com.kuit.baemin.dto.response;

import com.kuit.baemin.domain.review.Review;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class ReviewListRes {

    private Long restaurantId;
    private long reviewCount;
    private List<Item> reviews;

    public static ReviewListRes of(
            Long restaurantId,
            List<Review> reviews
    ) {
        return ReviewListRes.builder()
                .restaurantId(restaurantId)
                .reviewCount(reviews.size())
                .reviews(reviews.stream()
                        .map(Item::from)
                        .toList())
                .build();
    }

    @Getter
    @Builder
    public static class Item {

        private Long reviewId;
        private String nickname;
        private Integer rating;
        private String content;
        private LocalDateTime createdAt;

        public static Item from(Review review) {
            return Item.builder()
                    .reviewId(review.getId())
                    .nickname(review.getMember().getNickname())
                    .rating(review.getRating())
                    .content(review.getContent())
                    .createdAt(review.getCreatedAt())
                    .build();
        }
    }
}