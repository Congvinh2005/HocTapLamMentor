package com.springmasterclass.study.dto.record;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;


public record ProductRequest(
        Long id,
        @NotBlank(message = "Tên sản phẩm không được để trống" )
        String name,

        @NotNull(message = " Giá không được để trống ")
        @Positive(message = "Giá phải lớn hơn 0")
        BigDecimal price,

        String status
) {
}
