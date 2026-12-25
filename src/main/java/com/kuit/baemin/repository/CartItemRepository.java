package com.kuit.baemin.repository;

import com.kuit.baemin.domain.cart.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    List<CartItem> findAllByMember_Id(Long memberId);
}