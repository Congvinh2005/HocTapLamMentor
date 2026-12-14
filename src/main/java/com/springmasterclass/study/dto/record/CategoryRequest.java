package com.springmasterclass.study.dto.record;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;


public record CategoryRequest(

        Long id ,

        @NotBlank(message = "Tên danh mục không được để trống")
        String name,

        @Valid List<ProductRequest> products
        ) {
}
