package com.kuit.baemin.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class ReviewCreateReq {

    @NotNull(message = "회원 ID는 필수입니다.")
    private Long memberId;

    @NotNull(message = "별점은 필수.")
    @Min(value = 1, message = "별점은 1점 이상")
    @Max(value = 5, message = "별점은 5점 이하")
    private Integer rating;

    @NotBlank(message = "리뷰 내용은 필수")
    @Size(max=500, message = "리뷰 내용은 500자 이하")
    private String content;
}
