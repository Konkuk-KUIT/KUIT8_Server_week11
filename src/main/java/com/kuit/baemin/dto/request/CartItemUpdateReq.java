package com.kuit.baemin.dto.request;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class CartItemUpdateReq {

    @NotNull
    @Min(value = 1, message = "변경 수량은 적어도 1 이상입니다.")
    private Integer quantity;
}
