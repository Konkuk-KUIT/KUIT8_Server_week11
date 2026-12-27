package com.kuit.baemin.repository;

import com.kuit.baemin.domain.cartItem.CartItem;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByMemberIdAndMenuId(Long memberId, Long menuId);
    @EntityGraph(attributePaths = "menu")
    List<CartItem> findByMemberId(Long memberId);
    Optional<CartItem> findByMemberIdAndId(Long memberId,Long cartItemId);
    void deleteCartItemsByMemberId(Long memberId);
}
