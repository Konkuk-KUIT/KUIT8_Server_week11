package com.kuit.baemin.service;


import com.kuit.baemin.domain.menu.Menu;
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

    public List<MenuRes> getMenus(Long restaurantId){
        if(!restaurantRepository.existsById(restaurantId)){
           throw new GeneralException(ErrorStatus.RESTAURANT_NOT_FOUND);
        }
        List<Menu> menus = menuRepository.findByRestaurantId(restaurantId);

        return menus.stream().map(menu -> MenuRes.from(menu)).toList();
    }
}
