package com.kuit.baemin.dto.request;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class MenuUpdateReq {

    @NotBlank(message = "메뉴 이름은 필수입니다.")
    @Size(max = 100, message = "메뉴 이름은 100자 이하여야 합니다.")
    private String name;

    @NotNull(message = "메뉴 가격은 필수입니다.")
    @Positive(message = "메뉴 가격은 0보다 커야 합니다.")
    private Integer price;

    @Size(max = 500, message = "메뉴 설명은 500자 이하여야 합니다.")
    private String description;
}
