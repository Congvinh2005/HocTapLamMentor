package com.springmasterclass.study.dto.record;

// TODO [Bước 2.2]: Khai báo các field cho CategoryRequest (dùng cho cả API tạo mới và cập nhật Category)
// - @NotBlank(message = "Tên category không được để trống") String name
// - @Valid List<ProductRequest> products
//   => Nhớ gắn @Valid trước List<ProductRequest> để Spring validate luôn từng phần tử ProductRequest bên trong!
public record CategoryRequest(
        // TODO: Điền các field của CategoryRequest tại đây
) {
}
