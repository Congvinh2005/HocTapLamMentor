package com.springmasterclass.study.dto.record;

public record ProductResponse(
        Long id,
        String name,
        String category,
        String status,
        String price
) {
}
