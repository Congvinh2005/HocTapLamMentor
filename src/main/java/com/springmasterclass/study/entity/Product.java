package com.springmasterclass.study.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "products")
// TODO [Bước 1.3]: Đổi @Data thành @Getter và @Setter (giống Category, Patient, Checkup)
// Lý do: @Data tự sinh toString/equals/hashCode chứa mọi field, dễ gây lỗi StackOverflowError khi có quan hệ 2 chiều Category <-> Product.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private BigDecimal price;

    // TODO [Bước 1.4]: Thay field `private String category;` bên dưới bằng quan hệ @ManyToOne tới entity Category:
    // - @ManyToOne(fetch = FetchType.LAZY)
    // - @JoinColumn(name = "category_id", nullable = true)
    //   => BẮT BUỘC nullable = true vì Yêu cầu 3 cần giữ lại Product (gán category_id = NULL) khi xóa Category!
    // - private Category category;
    //
    // TODO [Bước 1.5]: Sau khi đổi kiểu field `category` từ String sang Category, nhớ cập nhật lại 3 chỗ đang dùng cũ:
    // 1. ProductRepository.java (p.category -> p.category.name)
    // 2. ProductSpecification.java (root.get("category") -> root.get("category").get("name"))
    // 3. ProductMapper.java (thêm @Mapping(source = "category.name", target = "category"))
    // (Lưu ý DB: nếu bảng products đã có cột `category` kiểu varchar từ bài trước, có thể xóa cột cũ hoặc tạo lại bảng cho sạch).
    private String category;
    private String status;
}
