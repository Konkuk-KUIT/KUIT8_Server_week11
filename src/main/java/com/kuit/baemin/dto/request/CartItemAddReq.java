package com.kuit.baemin.dto.request;


import jakarta.validation.constraints.*;
import lombok.Getter;

@Getter
public class CartItemAddReq {
    @NotNull(message = "메뉴의 id값 항목이 null이면 안됩니다.")
    private Long menuId;

    @NotNull
    @Min(value = 1, message = "적어도 1개의 메뉴는 담아야 합니다.")
    private Integer quantity;
}
