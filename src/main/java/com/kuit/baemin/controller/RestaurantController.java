package com.kuit.baemin.controller;

import com.kuit.baemin.common.dto.ApiResponse;
import com.kuit.baemin.dto.response.RestaurantRes;
import com.kuit.baemin.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;

    // 가게 상세 조회
    @GetMapping("/{restaurantId}")
    public ApiResponse<RestaurantRes> getRestaurant(
            @PathVariable Long restaurantId
    ) {
        return ApiResponse.of(
                restaurantService.getRestaurant(restaurantId)
        );
    }
}