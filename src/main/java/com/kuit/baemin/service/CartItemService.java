package com.kuit.baemin.service;


import com.kuit.baemin.domain.cartItem.CartItem;
import com.kuit.baemin.domain.member.Member;
import com.kuit.baemin.domain.menu.Menu;
import com.kuit.baemin.dto.request.CartItemAddReq;
import com.kuit.baemin.dto.request.CartItemUpdateReq;
import com.kuit.baemin.dto.response.CartItemRes;
import com.kuit.baemin.exception.GeneralException;
import com.kuit.baemin.exception.errorcode.ErrorStatus;
import com.kuit.baemin.repository.CartItemRepository;
import com.kuit.baemin.repository.MemberRepository;
import com.kuit.baemin.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CartItemService {
    private final CartItemRepository cartItemRepository;
    private final MemberRepository memberRepository;
    private final MenuRepository menuRepository;

    @Transactional
    public Long addCartItem(Long memberId, CartItemAddReq req) {
        Member member = memberRepository.findById(memberId).orElseThrow(()->new GeneralException(ErrorStatus.MEMBER_NOT_FOUND));              // ① 없으면 예외
        Menu menu = menuRepository.findById(req.getMenuId()).orElseThrow(()->new GeneralException(ErrorStatus.MENU_NOT_FOUND));                  // ② 없으면 예외

        Optional<CartItem> found = cartItemRepository.findByMemberIdAndMenuId(memberId, menu.getId());   // ③ 2단계에서 만든 메서드

        if (found.isPresent()) {
            CartItem cartItem = found.get();
            // 수량 더하기
            cartItem.addQuantity(req.getQuantity());
            return cartItem.getId();
        }

        // CartItem을 builder로 만들어 저장
        CartItem cartItem = CartItem.builder().member(member).menu(menu).quantity(req.getQuantity()).build();
        return cartItemRepository.save(cartItem).getId();
    }

    public List<CartItemRes> getCartItem(Long memberId){
        if(!memberRepository.existsById(memberId)){
            throw new GeneralException(ErrorStatus.MEMBER_NOT_FOUND);
        }

        List<CartItem> itemList = cartItemRepository.findByMemberId(memberId);
        return itemList.stream().map(item -> CartItemRes.from(item)).toList();

    }

    @Transactional
    public CartItemRes updateQuantity(Long memberId, Long cartItemId, CartItemUpdateReq req){
        CartItem cartItem = cartItemRepository.findByMemberIdAndId(memberId, cartItemId).orElseThrow(()-> new GeneralException(ErrorStatus.CARTITEM_NOT_FOUND));

        cartItem.changeQuantity(req.getQuantity());

        return CartItemRes.from(cartItem);
    }


    @Transactional
    public void deleteCartItem(Long memberId, Long cartItemId){
        CartItem cartItem = cartItemRepository.findByMemberIdAndId(memberId, cartItemId).orElseThrow(()-> new GeneralException(ErrorStatus.CARTITEM_NOT_FOUND));

       cartItemRepository.delete(cartItem);

    }

    @Transactional
    public void clearCart(Long memberId){
        if(!memberRepository.existsById(memberId)){
            throw new GeneralException(ErrorStatus.MEMBER_NOT_FOUND);
        }
        cartItemRepository.deleteCartItemsByMemberId(memberId);
    }
}
