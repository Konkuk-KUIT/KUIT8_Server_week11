package com.kuit.baemin.controller;

import com.kuit.baemin.common.dto.ApiResponse;
import com.kuit.baemin.dto.request.ReviewCreateReq;
import com.kuit.baemin.dto.response.RestaurantRes;
import com.kuit.baemin.dto.response.ReviewRes;
import com.kuit.baemin.service.RestaurantService;
import com.kuit.baemin.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final ReviewService reviewService;

    @GetMapping("/{restaurantId}")
    public ApiResponse<RestaurantRes> getRestaurant(@PathVariable Long restaurantId) {
        return ApiResponse.of(restaurantService.getRestaurant(restaurantId));
    }

    @GetMapping("/{restaurantId}/reviews")
    public ApiResponse<List<ReviewRes>> getReviews(@PathVariable Long restaurantId) {
        return ApiResponse.of(reviewService.getReviews(restaurantId));
    }

    @PostMapping("/{restaurantId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Long> createReview(@PathVariable Long restaurantId,
                                          @Valid @RequestBody ReviewCreateReq req) {
        return ApiResponse.of(reviewService.createReview(restaurantId, req));
    }
}
