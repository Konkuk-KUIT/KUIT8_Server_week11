package com.kuit.baemin.controller;

import com.kuit.baemin.common.dto.ApiResponse;
import com.kuit.baemin.dto.response.RestaurantRes;
import com.kuit.baemin.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

// 실제 로직은 모두 Service에서 처리하므로 Controller에서는 HTTP 요청을 받아 Service에 전달하고 결과를 응답하면 된다.
// 9주차에서 배웠던 Spring MVC의 URI 매핑 방식을 참고함

@RestController
@RequestMapping("/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;

    // 가게 상세 조회
    @GetMapping("/{restaurantId}")
    public ApiResponse<RestaurantRes> getRestaurant(
            @PathVariable Long restaurantId) {

        return ApiResponse.of(
                restaurantService.getRestaurant(restaurantId)
        );
    }
}
