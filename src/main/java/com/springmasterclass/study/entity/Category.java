package com.springmasterclass.study.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Categorys")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    // TODO [Bước 1.1]: Khai báo quan hệ @OneToMany với Product (1 Category - N Product)
    // - mappedBy = "category" (trùng tên field bên entity Product)
    // - cascade = {CascadeType.PERSIST, CascadeType.MERGE}
    //   => KHÔNG dùng CascadeType.ALL hay CascadeType.REMOVE vì Yêu cầu 3 không cho xóa Product khi xóa Category!
    //   => PERSIST: tạo Category mới tự lưu list Product mới (Yêu cầu 1).
    //   => MERGE: cập nhật Category tự lưu/cập nhật Product mới thêm vào (Yêu cầu 2).
    // - orphanRemoval = true
    //   => Khi xóa 1 Product khỏi list products lúc cập nhật Category, Hibernate tự DELETE product đó khỏi DB (Yêu cầu 2).
    //   => LƯU Ý BẪY JPA: orphanRemoval = true cũng sẽ tự xóa Product nếu bạn gọi categoryRepository.delete(category)!
    //      Xem hướng dẫn né bẫy này ở Bước 3.3, 3.4 và Bước 5.4 (hoặc cách 2: bỏ orphanRemoval và tự gọi productRepository.deleteAll khi update).
    // - Khởi tạo sẵn: private List<Product> products = new ArrayList<>();
    //   (Nhớ thêm @Builder.Default nếu dùng @Builder để tránh list bị null).

    // TODO [Bước 1.2]: Viết 2 helper method đồng bộ quan hệ 2 chiều (tránh category_id bị NULL trong DB):
    // - public void addProduct(Product product): thêm product vào this.products VÀ gọi product.setCategory(this)
    // - public void removeProduct(Product product): xóa product khỏi this.products VÀ gọi product.setCategory(null)


    @OneToMany(mappedBy = "Categorys", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Checkup> checkups = new ArrayList<>();


}
