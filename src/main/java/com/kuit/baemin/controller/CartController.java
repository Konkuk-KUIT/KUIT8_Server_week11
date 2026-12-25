package com.kuit.baemin.controller;

import com.kuit.baemin.common.dto.ApiResponse;
import com.kuit.baemin.dto.request.CartAddReq;
import com.kuit.baemin.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members/{memberId}/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/items")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<Long> addCartItem(
            @PathVariable Long memberId,
            @Valid @RequestBody CartAddReq req) {

        return ApiResponse.of(
                cartService.addCartItem(memberId, req)
        );
    }
}