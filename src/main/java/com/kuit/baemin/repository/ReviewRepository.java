package com.kuit.baemin.repository;

import com.kuit.baemin.domain.review.Review;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review,Long> {

    //해당 메서드로 리뷰를 조회할 때 회원과 가게 정보도 함께 가져오도록 지정
    @EntityGraph(attributePaths = {"member", "restaurant"})
    List<Review> findByRestaurantId(Long restaurantId, Sort sort);
}
