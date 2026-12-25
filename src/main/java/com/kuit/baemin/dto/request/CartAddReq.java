package com.kuit.baemin.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

@Getter
public class CartAddReq {

    @NotNull
    @Min(1)
    private Long menuId;

    @NotNull
    @Min(1)
    private Integer quantity;
}