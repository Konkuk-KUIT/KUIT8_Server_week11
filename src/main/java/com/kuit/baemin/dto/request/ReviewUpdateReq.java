package com.kuit.baemin.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class ReviewUpdateReq {

    @Min(value = 1, message = "별점은 최소 1점입니다.")
    @Max(value = 5, message = "별점은 최대 5점입니다.")
    private Integer rating;

    @Size(max = 500, message = "리뷰는 500자 이하로 작성해주세요.")
    @Pattern(regexp = "(?s).*\\S.*",
            message = "리뷰 내용은 공백일 수 없습니다.")
    private String content;
}
