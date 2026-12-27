package com.kuit.baemin.service;

import com.kuit.baemin.domain.Restaurant.Restaurant;
import com.kuit.baemin.domain.member.Member;
import com.kuit.baemin.domain.review.Review;
import com.kuit.baemin.dto.request.ReviewCreateReq;
import com.kuit.baemin.dto.request.ReviewUpdateReq;
import com.kuit.baemin.dto.response.ReviewCreateRes;
import com.kuit.baemin.dto.response.ReviewDeleteRes;
import com.kuit.baemin.dto.response.ReviewListRes;
import com.kuit.baemin.dto.response.ReviewRes;
import com.kuit.baemin.dto.response.ReviewUpdateRes;
import com.kuit.baemin.exception.GeneralException;
import com.kuit.baemin.exception.errorcode.ErrorStatus;
import com.kuit.baemin.repository.MemberRepository;
import com.kuit.baemin.repository.RestaurantRepository;
import com.kuit.baemin.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final RestaurantRepository restaurantRepository;
    private final MemberRepository memberRepository;

    // 1. 가게별 리뷰 목록 조회
    public ReviewListRes getReviews(Long restaurantId) {

        if (!restaurantRepository.existsById(restaurantId)) {
            throw new GeneralException(ErrorStatus.NOT_FOUND);
        }

        List<Review> reviews = reviewRepository
                .findByRestaurantIdOrderByCreatedAtDesc(
                        restaurantId
                );

        return ReviewListRes.of(restaurantId, reviews);
    }

    // 2. 리뷰 단건 조회
    public ReviewRes getReview(Long reviewId) {

        Review review = findReview(reviewId);

        return ReviewRes.from(review);
    }

    // 3. 리뷰 작성
    @Transactional
    public ReviewCreateRes createReview(
            Long restaurantId,
            ReviewCreateReq req
    ) {

        Restaurant restaurant = restaurantRepository
                .findById(restaurantId)
                .orElseThrow(() ->
                        new GeneralException(ErrorStatus.NOT_FOUND));

        Member member = memberRepository
                .findById(req.getMemberId())
                .orElseThrow(() ->
                        new GeneralException(ErrorStatus.MEMBER_NOT_FOUND));

        Review review = Review.builder()
                .restaurant(restaurant)
                .member(member)
                .rating(req.getRating())
                .content(req.getContent())
                .build();

        Review savedReview = reviewRepository.save(review);

        return ReviewCreateRes.from(savedReview);
    }

    // 4. 리뷰 수정
    @Transactional
    public ReviewUpdateRes updateReview(
            Long reviewId,
            ReviewUpdateReq req
    ) {

        if (req.getRating() == null && req.getContent() == null) {
            throw new GeneralException(ErrorStatus.BAD_REQUEST);
        }

        Review review = findReview(reviewId);

        review.update(
                req.getRating(),
                req.getContent()
        );

        reviewRepository.flush();

        return ReviewUpdateRes.from(review);
    }

    // 5. 리뷰 삭제
    @Transactional
    public ReviewDeleteRes deleteReview(Long reviewId) {

        Review review = findReview(reviewId);

        ReviewDeleteRes response = ReviewDeleteRes.from(review);

        reviewRepository.delete(review);

        return response;
    }

    // 공통 리뷰 조회 메서드
    private Review findReview(Long reviewId) {

        return reviewRepository.findById(reviewId)
                .orElseThrow(() ->
                        new GeneralException(ErrorStatus.NOT_FOUND));
    }
}