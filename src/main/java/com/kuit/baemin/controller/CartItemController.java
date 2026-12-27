package com.kuit.baemin.controller;


import com.kuit.baemin.common.dto.ApiResponse;
import com.kuit.baemin.domain.cartItem.CartItem;
import com.kuit.baemin.dto.request.CartItemAddReq;
import com.kuit.baemin.dto.request.CartItemUpdateReq;
import com.kuit.baemin.dto.response.CartItemRes;
import com.kuit.baemin.service.CartItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members/{memberId}/cart-items")
@RequiredArgsConstructor
public class CartItemController {

    private final  CartItemService cartItemService;
    @PostMapping
    @ResponseStatus(org.springframework.http.HttpStatus.CREATED)
    public ApiResponse<Long> addCartItem(@PathVariable Long memberId, @Valid @RequestBody CartItemAddReq req){
        return ApiResponse.of(cartItemService.addCartItem(memberId, req));
    }

    @GetMapping
    public ApiResponse<List<CartItemRes>> getCartItems(@PathVariable Long memberId){
        return ApiResponse.of(cartItemService.getCartItem(memberId));
    }

    @PatchMapping("/{cartItemId}")
    public ApiResponse<CartItemRes> changeItemQuantity(@PathVariable Long memberId, @PathVariable Long cartItemId, @Valid @RequestBody CartItemUpdateReq req){
        return ApiResponse.of(cartItemService.updateQuantity(memberId, cartItemId, req));
    }

    @DeleteMapping("/{cartItemId}")
    public ApiResponse<Void> deleteItem(@PathVariable Long memberId, @PathVariable Long cartItemId){
        cartItemService.deleteCartItem(memberId, cartItemId);
        return ApiResponse.of(null);
    }

    @DeleteMapping
    public ApiResponse<Void> deleteAllItems(@PathVariable Long memberId){
        cartItemService.clearCart(memberId);
        return ApiResponse.of(null);
    }
}
