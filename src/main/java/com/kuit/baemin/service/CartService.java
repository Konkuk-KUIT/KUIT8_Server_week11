package com.kuit.baemin.service;

import com.kuit.baemin.domain.cart.CartItem;
import com.kuit.baemin.domain.member.Member;
import com.kuit.baemin.domain.menu.Menu;
import com.kuit.baemin.dto.request.CartAddReq;
import com.kuit.baemin.dto.response.CartItemRes;
import com.kuit.baemin.exception.GeneralException;
import com.kuit.baemin.exception.MemberException;
import com.kuit.baemin.exception.errorcode.ErrorStatus;
import com.kuit.baemin.repository.CartItemRepository;
import com.kuit.baemin.repository.MemberRepository;
import com.kuit.baemin.repository.MenuRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.ArrayList;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CartService {

    private final MemberRepository memberRepository;
    private final MenuRepository menuRepository;
    private final CartItemRepository cartItemRepository;

    // 장바구니 메뉴 담기
    @Transactional
    public Long addCartItem(Long memberId, CartAddReq req) {

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() ->
                        new MemberException(ErrorStatus.MEMBER_NOT_FOUND));

        Menu menu = menuRepository.findById(req.getMenuId())
                .orElseThrow(() ->
                        new GeneralException(ErrorStatus.MENU_NOT_FOUND));

        for (CartItem item : cartItemRepository.findAllByMember_Id(memberId)) {

            if (!item.getMenu().getRestaurant().getId()
                    .equals(menu.getRestaurant().getId())) {

                throw new GeneralException(
                        ErrorStatus.CART_RESTAURANT_CONFLICT);
            }
        }

        CartItem cartItem = CartItem.builder()
                .member(member)
                .menu(menu)
                .quantity(req.getQuantity())
                .build();

        return cartItemRepository.save(cartItem).getId();
    }

    // 장바구니 목록 조회
    public List<CartItemRes> getCartItems(Long memberId) {

        if (!memberRepository.existsById(memberId)) {
            throw new MemberException(ErrorStatus.MEMBER_NOT_FOUND);
        }

        List<CartItem> items =
                cartItemRepository.findAllByMember_Id(memberId);

        List<CartItemRes> result = new ArrayList<>();

        for (CartItem item : items) {
            result.add(CartItemRes.from(item));
        }

        return result;
    }
}