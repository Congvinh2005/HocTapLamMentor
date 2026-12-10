package com.springmasterclass.study.dto.record;

// TODO [Bước 2.1]: Khai báo các field cho ProductRequest (dùng cho từng product gửi kèm trong CategoryRequest)
// - Long id: có thể null (nếu null => product mới cần thêm; nếu có id => product đã tồn tại cần giữ lại/cập nhật khi update Category)
// - @NotBlank(message = "Tên sản phẩm không được để trống") String name
// - @NotNull(message = "Giá không được để trống") @Positive(message = "Giá phải lớn hơn 0") BigDecimal price
// - String status (có thể mặc định là "Active" nếu client không truyền)
public record ProductRequest(
        // TODO: Điền các field của ProductRequest tại đây
) {
}
