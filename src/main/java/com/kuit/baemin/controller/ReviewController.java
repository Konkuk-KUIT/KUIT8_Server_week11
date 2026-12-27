package com.kuit.baemin.controller;

import com.kuit.baemin.common.dto.ApiResponse;
import com.kuit.baemin.dto.request.ReviewCreateReq;
import com.kuit.baemin.dto.request.ReviewUpdateReq;
import com.kuit.baemin.dto.response.ReviewCreateRes;
import com.kuit.baemin.dto.response.ReviewDeleteRes;
import com.kuit.baemin.dto.response.ReviewListRes;
import com.kuit.baemin.dto.response.ReviewRes;
import com.kuit.baemin.dto.response.ReviewUpdateRes;
import com.kuit.baemin.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // 1. 가게별 리뷰 목록 조회
    @GetMapping("/restaurants/{restaurantId}/reviews")
    public ApiResponse<ReviewListRes> getReviews(
            @PathVariable Long restaurantId
    ) {
        return ApiResponse.of(
                reviewService.getReviews(restaurantId)
        );
    }

    // 2. 리뷰 단건 조회
    @GetMapping("/reviews/{reviewId}")
    public ApiResponse<ReviewRes> getReview(
            @PathVariable Long reviewId
    ) {
        return ApiResponse.of(
                reviewService.getReview(reviewId)
        );
    }

    // 3. 리뷰 작성
    @PostMapping("/restaurants/{restaurantId}/reviews")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<ReviewCreateRes> createReview(
            @PathVariable Long restaurantId,
            @Valid @RequestBody ReviewCreateReq req
    ) {
        return ApiResponse.of(
                reviewService.createReview(restaurantId, req)
        );
    }

    // 4. 리뷰 수정
    @PatchMapping("/reviews/{reviewId}")
    public ApiResponse<ReviewUpdateRes> updateReview(
            @PathVariable Long reviewId,
            @Valid @RequestBody ReviewUpdateReq req
    ) {
        return ApiResponse.of(
                reviewService.updateReview(reviewId, req)
        );
    }

    // 5. 리뷰 삭제
    @DeleteMapping("/reviews/{reviewId}")
    public ApiResponse<ReviewDeleteRes> deleteReview(
            @PathVariable Long reviewId
    ) {
        return ApiResponse.of(
                reviewService.deleteReview(reviewId)
        );
    }
}