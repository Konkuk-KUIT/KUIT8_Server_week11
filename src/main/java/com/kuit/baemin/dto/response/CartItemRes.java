package com.kuit.baemin.dto.response;


import com.kuit.baemin.domain.cartItem.CartItem;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CartItemRes {
    private Long menuId;
    private Long cartItemId;
    private int quantity;
    private String menuName;
    private int price;


    public static CartItemRes from(CartItem cartItem){
        return CartItemRes.builder()
                .menuId(cartItem.getMenu().getId())
                .cartItemId(cartItem.getId())
                .quantity(cartItem.getQuantity())
                .menuName(cartItem.getMenu().getName())
                .price(cartItem.getMenu().getPrice())
                .build();
    }

}
