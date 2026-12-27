package com.kuit.baemin.dto.request;

import jakarta.persistence.GeneratedValue;
import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class ReviewCreateReq {

    @NotNull(message = "회원 ID는 필수입니다.")
    @Positive(message = "회원 ID는 양수여야 합니다.")
    private Long memberId;

    @NotNull(message = "별점은 필수입니다.")
    @Min(value = 1, message = "별점은 최소 1점입니다.")
    @Max(value = 5, message = "별점은 최대 5점입니다.")
    private Integer rating;

    @NotBlank(message = "리뷰 내용은 필수입니다.")
    @Size(max = 500, message = "리뷰는 500자 이하로 작성해주세요.")
    private String content;
}
