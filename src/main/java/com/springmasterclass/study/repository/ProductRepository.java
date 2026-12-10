package com.springmasterclass.study.repository;

import com.springmasterclass.study.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    // TODO [Bước 1.5]: Sau khi đổi Product.category từ String sang Entity Category, sửa lại `p.category` thành `p.category.name`
    @Query("SELECT p FROM Product p WHERE p.category = :category AND p.status = 'Active'")
    Page<Product> findActiveByCategory(@Param("category") String category, Pageable pageable);

    // TODO [Bước 3.4]: (Cho Yêu cầu 3 - Xóa Category nhưng KHÔNG xóa Product)
    // Viết method gỡ liên kết khóa ngoại (set category_id = NULL) cho tất cả Product thuộc categoryId trước khi xóa Category:
    // @Modifying
    // @Query("UPDATE Product p SET p.category = null WHERE p.category.id = :categoryId")
    // void detachProductsFromCategory(@Param("categoryId") Long categoryId);
}
