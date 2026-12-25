package com.kuit.baemin.dto.response;

import com.kuit.baemin.domain.menu.Menu;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class MenuRes {

    private Long id;
    private Long restaurantId;
    private String name;
    private Integer price;
    private String description;

    public static MenuRes from(Menu menu) {
        return new MenuRes(
                menu.getId(),
                menu.getRestaurant().getId(),
                menu.getName(),
                menu.getPrice(),
                menu.getDescription()
        );
    }
}
