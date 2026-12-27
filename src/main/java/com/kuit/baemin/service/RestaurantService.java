package com.kuit.baemin.service;

import com.kuit.baemin.domain.Restaurant.Restaurant;
import com.kuit.baemin.dto.response.RestaurantRes;
import com.kuit.baemin.exception.GeneralException;
import com.kuit.baemin.exception.errorcode.ErrorStatus;
import com.kuit.baemin.repository.RestaurantRepository;
import com.kuit.baemin.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final ReviewRepository reviewRepository;

    // 가게 상세 조회
    public RestaurantRes getRestaurant(Long restaurantId) {

        // 1. 가게 정보 조회
        Restaurant restaurant = restaurantRepository
                .findById(restaurantId)
                .orElseThrow(() ->
                        new GeneralException(ErrorStatus.NOT_FOUND));

        // 2. 평균 별점 조회
        Double averageRating = reviewRepository
                .findAverageRatingByRestaurantId(restaurantId);

        // 3. 리뷰 개수 조회
        long reviewCount = reviewRepository
                .countByRestaurantId(restaurantId);

        // 4. Response DTO로 변환
        return RestaurantRes.of(
                restaurant,
                averageRating,
                reviewCount
        );
    }
}