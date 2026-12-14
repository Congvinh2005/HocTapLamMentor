package com.springmasterclass.study.entity.product;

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

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = true)
    private Category category;
    private String status;
}
