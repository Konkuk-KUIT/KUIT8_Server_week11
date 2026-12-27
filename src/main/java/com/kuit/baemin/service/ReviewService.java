package com.kuit.baemin.service;

import com.kuit.baemin.domain.Restaurant.Restaurant;
import com.kuit.baemin.domain.member.Member;
import com.kuit.baemin.domain.review.Review;
import com.kuit.baemin.dto.request.ReviewCreateReq;
import com.kuit.baemin.dto.request.ReviewUpdateReq;
import com.kuit.baemin.dto.response.ReviewRes;
import com.kuit.baemin.exception.MemberException;
import com.kuit.baemin.exception.RestaurantException;
import com.kuit.baemin.exception.ReviewException;
import com.kuit.baemin.repository.MemberRepository;
import com.kuit.baemin.repository.RestaurantRepository;
import com.kuit.baemin.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static com.kuit.baemin.exception.errorcode.ErrorStatus.*;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewService {
    private final MemberRepository memberRepository;
    private final RestaurantRepository restaurantRepository;
    private final ReviewRepository reviewRepository;

    private Review findReviewById(Long reviewId) {
        return reviewRepository.findById(reviewId)
                .orElseThrow(() -> new ReviewException(REVIEW_NOT_FOUND));
    }

    @Transactional
    public Long createReview(Long restaurantId, ReviewCreateReq req) {
        Member member = memberRepository
                .findById(req.getMemberId())
                .orElseThrow(() -> new MemberException(MEMBER_NOT_FOUND));

        Restaurant restaurant = restaurantRepository
                .findById(restaurantId)
                .orElseThrow(() -> new RestaurantException(RESTAURANT_NOT_FOUND));

        Review review = Review.builder()
                .member(member)
                .restaurant(restaurant)
                .content(req.getContent())
                .rating(req.getRating())
                .build();

        return reviewRepository.save(review).getId();
    }

    public ReviewRes getReview(Long reviewId) {
        Review review = findReviewById(reviewId);

        return ReviewRes.from(review);
    }

    public List<ReviewRes> getReviews(Long restaurantId, String sort) {

        // 1. 가게 존재 여부 확인
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new RestaurantException(RESTAURANT_NOT_FOUND);
        }

        // 2. 정렬 기준 설정
        Sort sortOption;

        if ("rating".equals(sort)) {
            sortOption = Sort.by(Sort.Direction.DESC, "rating");
        } else {
            sortOption = Sort.by(Sort.Direction.DESC, "createdAt");
        }
        // 3. 리뷰 목록 조회
        List<Review> reviews = reviewRepository.findByRestaurantId(restaurantId, sortOption);
        // 4. DTO 리스트로 변환하여 반환
        return reviews.stream()
                .map(ReviewRes::from)
                .toList();
    }

    @Transactional
    public ReviewRes updateReview(Long reviewId, ReviewUpdateReq req) {

        // 1. 수정할 내용이 존재하는지 검사
        if (req.getContent() == null && req.getRating() == null)
            throw new ReviewException(BAD_REQUEST);
        // 2. 리뷰 조회 및 예외 처리
        Review review = findReviewById(reviewId);
        // 3. 리뷰 엔티티 수정
        review.update(req.getContent(), req.getRating());
        // 4. 수정된 엔티티를 DTO로 변환하여 반환
        return ReviewRes.from(review);
    }

    @Transactional
    public Long deleteReview(Long reviewId) {

        // 1. 리뷰 조회 및 존재 여부 확인
        Review review = findReviewById(reviewId);

        // 2. 리뷰 삭제
        reviewRepository.delete(review);
        // 3. 삭제한 리뷰 ID 반환
        return reviewId;
    }
}


