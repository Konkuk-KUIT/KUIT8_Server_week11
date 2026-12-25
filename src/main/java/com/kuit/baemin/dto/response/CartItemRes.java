package com.kuit.baemin.dto.response;

import com.kuit.baemin.domain.cart.CartItem;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class CartItemRes {

    private Long cartItemId;
    private Long menuId;
    private String restaurantName;
    private String menuName;
    private Integer price;
    private Integer quantity;
    private Integer totalPrice;

    public static CartItemRes from(CartItem item) {

        return CartItemRes.builder()
                .cartItemId(item.getId())
                .menuId(item.getMenu().getId())
                .restaurantName(item.getMenu().getRestaurant().getName())
                .menuName(item.getMenu().getName())
                .price(item.getMenu().getPrice())
                .quantity(item.getQuantity())
                .totalPrice(item.getMenu().getPrice() * item.getQuantity())
                .build();
    }
}