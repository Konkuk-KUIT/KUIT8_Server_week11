package com.kuit.baemin.controller;

import com.kuit.baemin.common.dto.ApiResponse;
import com.kuit.baemin.dto.request.MenuCreateReq;
import com.kuit.baemin.dto.request.MenuUpdateReq;
import com.kuit.baemin.dto.response.MenuRes;
import com.kuit.baemin.service.MenuService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    // 가게 메뉴 목록 조회
    @GetMapping("/restaurants/{restaurantId}/menus")
    public ApiResponse<List<MenuRes>> getMenus(
            @PathVariable Long restaurantId) {

        return ApiResponse.of(
                menuService.getMenus(restaurantId)
        );
    }

    // 메뉴 단건 조회
    @GetMapping("/menus/{menuId}")
    public ApiResponse<MenuRes> getMenu(
            @PathVariable Long menuId) {

        return ApiResponse.of(
                menuService.getMenu(menuId)
        );
    }

    // 메뉴 등록
    @PostMapping("/restaurants/{restaurantId}/menus")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<MenuRes> createMenu(
            @PathVariable Long restaurantId,
            @Valid @RequestBody MenuCreateReq req) {

        return ApiResponse.of(
                menuService.createMenu(restaurantId, req)
        );
    }

    // 메뉴 수정
    @PutMapping("/menus/{menuId}")
    public ApiResponse<MenuRes> updateMenu(
            @PathVariable Long menuId,
            @Valid @RequestBody MenuUpdateReq req) {

        return ApiResponse.of(
                menuService.updateMenu(menuId, req)
        );
    }

    // 메뉴 삭제
    @DeleteMapping("/menus/{menuId}")
    public ApiResponse<Long> deleteMenu(
            @PathVariable Long menuId) {

        return ApiResponse.of(
                menuService.deleteMenu(menuId)
        );
    }
}
