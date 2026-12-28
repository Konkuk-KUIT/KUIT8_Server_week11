package com.kuit.baemin.service;

import com.kuit.baemin.dto.response.RestaurantRes;
import com.kuit.baemin.exception.GeneralException;
import com.kuit.baemin.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.kuit.baemin.exception.errorcode.ErrorStatus.RESTAURANT_NOT_FOUND;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    public RestaurantRes getRestaurant(Long restaurantId) {
        return RestaurantRes.from(restaurantRepository.findById(restaurantId)
                .orElseThrow(() -> new GeneralException(RESTAURANT_NOT_FOUND)));
    }
}
