package com.springmasterclass.study.dto.record;

// TODO [Bước 2.3]: Khai báo các field cho CategoryResponse
// - Long id
// - String name
// - List<ProductResponse> products
// (Lưu ý: KHÔNG trả trực tiếp Entity Category ra Controller để tránh lỗi vòng lặp vô hạn JSON Jackson và LazyInitializationException)
public record CategoryResponse(
        // TODO: Điền các field của CategoryResponse tại đây
) {
}
