package com.kuit.baemin.service;

import com.kuit.baemin.domain.Restaurant.Restaurant;
import com.kuit.baemin.domain.menu.Menu;
import com.kuit.baemin.dto.request.MenuCreateReq;
import com.kuit.baemin.dto.request.MenuUpdateReq;
import com.kuit.baemin.dto.response.MenuRes;
import com.kuit.baemin.exception.GeneralException;
import com.kuit.baemin.exception.errorcode.ErrorStatus;
import com.kuit.baemin.repository.MenuRepository;
import com.kuit.baemin.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MenuService {

    private final MenuRepository menuRepository;
    private final RestaurantRepository restaurantRepository;

    // 메뉴 목록 조회
    public List<MenuRes> getMenus(Long restaurantId) {

        findRestaurant(restaurantId);

        return menuRepository
                .findByRestaurant_IdOrderByIdAsc(restaurantId)
                .stream()
                .map(MenuRes::from)
                .toList();
    }

    // 메뉴 단건 조회
    public MenuRes getMenu(Long menuId) {

        Menu menu = findMenu(menuId);

        return MenuRes.from(menu);
    }

    // 메뉴 등록
    @Transactional
    public MenuRes createMenu(Long restaurantId, MenuCreateReq req) {

        Restaurant restaurant = findRestaurant(restaurantId);

        Menu menu = Menu.builder()
                .restaurant(restaurant)
                .name(req.getName())
                .price(req.getPrice())
                .description(req.getDescription())
                .build();

        Menu savedMenu = menuRepository.save(menu);

        return MenuRes.from(savedMenu);
    }

    // 메뉴 수정
    @Transactional
    public MenuRes updateMenu(Long menuId, MenuUpdateReq req) {

        Menu menu = findMenu(menuId);

        menu.update(
                req.getName(),
                req.getPrice(),
                req.getDescription()
        );

        return MenuRes.from(menu);
    }

    // 메뉴 삭제
    @Transactional
    public Long deleteMenu(Long menuId) {

        Menu menu = findMenu(menuId);

        menuRepository.delete(menu);

        return menuId;
    }

    // 가게 존재 여부 확인 및 조회
    private Restaurant findRestaurant(Long restaurantId) {

        return restaurantRepository.findById(restaurantId)
                .orElseThrow(() ->
                        new GeneralException(ErrorStatus.RESTAURANT_NOT_FOUND));
    }

    // 메뉴 존재 여부 확인 및 조회 (공통 파트, 조회 수정 삭제 세 기능 모두 일단 메뉴가 있는지 봐야함)
    private Menu findMenu(Long menuId) {

        return menuRepository.findById(menuId)
                .orElseThrow(() ->
                        new GeneralException(ErrorStatus.MENU_NOT_FOUND));
    }
}
