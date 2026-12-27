package com.kuit.baemin.repository;

import com.kuit.baemin.domain.review.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByRestaurantIdOrderByCreatedAtDesc(
            Long restaurantId
    );

    // 특정 가게의 리뷰 개수 조회
    long countByRestaurantId(Long restaurantId);

    // 특정 가게의 평균 별점 조회
    @Query("""
        SELECT COALESCE(AVG(r.rating), 0.0)
        FROM Review r
        WHERE r.restaurant.id = :restaurantId
        """)
    Double findAverageRatingByRestaurantId(
            @Param("restaurantId") Long restaurantId
    );
}
