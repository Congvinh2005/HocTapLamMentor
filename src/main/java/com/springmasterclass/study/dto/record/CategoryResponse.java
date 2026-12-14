package com.springmasterclass.study.dto.record;

import java.util.List;

public record CategoryResponse(
        // TODO: Điền các field của CategoryResponse tại đây
        Long id,
        String name,
        List<ProductResponse> products
) {
}
