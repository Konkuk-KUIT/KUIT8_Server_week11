package com.kuit.baemin.dto.response;

import com.kuit.baemin.domain.Restaurant.Restaurant;
import com.kuit.baemin.domain.Restaurant.RestaurantStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class RestaurantRes {

    private Long id;
    private String name;
    private String address;
    private RestaurantStatus status;

    // DB에서 조회한 Restaurant Entity를 클라이언트에게 전달할 Response DTO 형태로 변환하는 메서드
    public static RestaurantRes from(Restaurant restaurant) {
        return new RestaurantRes(
                restaurant.getId(),
                restaurant.getName(),
                restaurant.getAddress(),
                restaurant.getStatus()
        );
    }
}

