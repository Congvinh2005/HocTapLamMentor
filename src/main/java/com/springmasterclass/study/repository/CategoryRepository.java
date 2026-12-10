package com.springmasterclass.study.repository;

import com.springmasterclass.study.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// TODO [Bước 3.1]: Interface đã kế thừa JpaRepository<Category, Long>, bổ sung thêm các query tối ưu bên dưới:
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // TODO [Bước 3.2]: Viết query LEFT JOIN FETCH để lấy Category kèm danh sách products trong 1 câu SQL (tránh N+1 giống bài Patient):
    // @Query("SELECT c FROM Category c LEFT JOIN FETCH c.products WHERE c.id = :id")
    // Optional<Category> findByIdWithProducts(@Param("id") Long id);
    //
    // (Tùy chọn nếu làm thêm API GET all categories):
    // @Query("SELECT DISTINCT c FROM Category c LEFT JOIN FETCH c.products")
    // List<Category> findAllWithProducts();

    // TODO [Bước 3.3]: (QUAN TRỌNG cho Yêu cầu 3 nếu bạn bật orphanRemoval = true trên Category.products)
    // Viết query xóa Category trực tiếp bằng JPQL để KHÔNG kích hoạt cơ chế orphanRemoval xóa nhầm các Product con:
    // @Modifying
    // @Query("DELETE FROM Category c WHERE c.id = :id")
    // void deleteCategoryByIdOnly(@Param("id") Long id);
}
