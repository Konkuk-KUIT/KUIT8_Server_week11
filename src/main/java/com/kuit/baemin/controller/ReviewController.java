package com.kuit.baemin.controller;

import com.kuit.baemin.common.dto.ApiResponse;
import com.kuit.baemin.dto.request.ReviewCreateReq;
import com.kuit.baemin.dto.request.ReviewUpdateReq;
import com.kuit.baemin.dto.response.ReviewRes;
import com.kuit.baemin.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ReviewController {
    private final ReviewService reviewService;

    @PostMapping("/restaurants/{restaurantId}/reviews")
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    public ApiResponse<Long> createReview(
            @PathVariable Long restaurantId,
            @Valid @RequestBody ReviewCreateReq req) {
        return ApiResponse.of(reviewService.createReview(restaurantId, req));
    }

    @GetMapping("/reviews/{reviewId}")
    public ApiResponse<ReviewRes> getReview(@PathVariable Long reviewId) {
        return ApiResponse.of(reviewService.getReview(reviewId));
    }

    @GetMapping("/restaurants/{restaurantId}/reviews")
    public ApiResponse<List<ReviewRes>> getReviews(
            @PathVariable Long restaurantId,
            @RequestParam(defaultValue = "latest") String sort) {
        return ApiResponse.of(reviewService.getReviews(restaurantId, sort));
    }

    @PatchMapping("/reviews/{reviewId}")
    public ApiResponse<ReviewRes> updateReview(
            @PathVariable Long reviewId,
            @Valid @RequestBody ReviewUpdateReq req) {
        return ApiResponse.of(reviewService.updateReview(reviewId, req));
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ApiResponse<Long> deleteReview(
            @PathVariable Long reviewId) {
        return ApiResponse.of(reviewService.deleteReview(reviewId));
    }
}
