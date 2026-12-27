package com.kuit.baemin.dto.response;

import com.kuit.baemin.domain.Restaurant.Restaurant;
import com.kuit.baemin.domain.Restaurant.RestaurantStatus;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RestaurantRes {

    private Long restaurantId;
    private String name;
    private String address;
    private RestaurantStatus status;
    private double averageRating;
    private long reviewCount;

    public static RestaurantRes of(
            Restaurant restaurant,
            Double averageRating,
            long reviewCount
    ) {
        return RestaurantRes.builder()
                .restaurantId(restaurant.getId())
                .name(restaurant.getName())
                .address(restaurant.getAddress())
                .status(restaurant.getStatus())
                .averageRating(averageRating == null
                        ? 0.0
                        : Math.round(averageRating * 10) / 10.0)
                .reviewCount(reviewCount)
                .build();
    }
}