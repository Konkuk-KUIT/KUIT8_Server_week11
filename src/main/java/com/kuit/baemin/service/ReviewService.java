package com.kuit.baemin.service;

import com.kuit.baemin.domain.Restaurant.Restaurant;
import com.kuit.baemin.domain.member.Member;
import com.kuit.baemin.domain.review.Review;
import com.kuit.baemin.dto.request.ReviewCreateReq;
import com.kuit.baemin.dto.request.ReviewUpdateReq;
import com.kuit.baemin.dto.response.ReviewRes;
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

    public List<ReviewRes> getReviews(Long restaurantId) {
        if (!restaurantRepository.existsById(restaurantId)) {
            throw new GeneralException(ErrorStatus.RESTAURANT_NOT_FOUND);
        }
        return reviewRepository.findByRestaurantIdOrderByCreatedAtDesc(restaurantId)
                .stream()
                .map(ReviewRes::from)
                .toList();
    }

    public ReviewRes getReview(Long reviewId) {
        return ReviewRes.from(findReview(reviewId));
    }

    @Transactional
    public Long createReview(Long restaurantId, ReviewCreateReq req) {
        Restaurant restaurant = restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new GeneralException(ErrorStatus.RESTAURANT_NOT_FOUND));
        Member member = memberRepository.findById(req.getMemberId())
                .orElseThrow(() -> new GeneralException(ErrorStatus.MEMBER_NOT_FOUND));

        Review review = Review.builder()
                .restaurant(restaurant)
                .member(member)
                .rating(req.getRating())
                .content(req.getContent())
                .build();
        return reviewRepository.save(review).getId();
    }

    @Transactional
    public ReviewRes updateReview(Long reviewId, ReviewUpdateReq req) {
        Review review = findReview(reviewId);
        review.update(req.getRating(), req.getContent());
        reviewRepository.flush();
        return ReviewRes.from(review);
    }

    @Transactional
    public void deleteReview(Long reviewId) {
        reviewRepository.delete(findReview(reviewId));
    }

    private Review findReview(Long reviewId) {
        return reviewRepository.findById(reviewId)
                .orElseThrow(() -> new GeneralException(ErrorStatus.REVIEW_NOT_FOUND));
    }
}
