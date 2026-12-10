package com.springmasterclass.study.service.impl;

import com.springmasterclass.study.service.CategoryService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ICategoryService implements CategoryService {

    // TODO [Bước 5.1]: Inject các dependency cần thiết (vì có @RequiredArgsConstructor + makeFinal = true nên chỉ cần khai báo field):
    // - CategoryRepository categoryRepository;
    // - ProductRepository productRepository;
    // - ProductMapper productMapper; (hoặc tự viết hàm helper map Product -> ProductResponse)

    // TODO [Bước 5.2]: Implement createCategory(CategoryRequest request) — [Yêu cầu 1: Tạo category kèm danh sách product mới]
    // 1. Gắn @Transactional
    // 2. Tạo mới entity Category với name từ request.
    // 3. Nếu request.products() != null:
    //    - Duyệt từng ProductRequest -> tạo mới entity Product (name, price, status).
    //    - Gọi category.addProduct(product) để đồng bộ quan hệ 2 chiều (đảm bảo product.setCategory(category) được gọi!).
    // 4. Gọi Category saved = categoryRepository.save(category);
    //    => Nhờ CascadeType.PERSIST, Hibernate sẽ tự động INSERT cả Category và tất cả Product mới.
    // 5. Map `saved` sang CategoryResponse và return.

    // TODO [Bước 5.3]: Implement updateCategory(Long id, CategoryRequest request) — [Yêu cầu 2: Cập nhật category, thêm product mới, xóa product khỏi list và xóa luôn khỏi DB]
    // 1. Gắn @Transactional
    // 2. Tìm Category theo id (dùng categoryRepository.findByIdWithProducts(id), nếu không tồn tại -> ném RuntimeException).
    // 3. Cập nhật tên category: category.setName(request.name()).
    // 4. Đồng bộ danh sách products theo request.products() (nếu request.products() == null thì coi như list rỗng):
    //    a) XÓA các product không còn nằm trong danh sách gửi lên:
    //       - Lấy tập Set<Long> incomingIds gồm các item.id() != null trong request.products().
    //       - Tìm các Product trong category.getProducts() có id KHÔNG thuộc incomingIds:
    //         * Dùng Iterator hoặc removeIf để gỡ khỏi category.getProducts() và gọi p.setCategory(null).
    //         * Nếu bật orphanRemoval = true: Hibernate sẽ TỰ ĐỘNG chạy SQL DELETE các product bị gỡ ra khỏi list!
    //         * Nếu KHÔNG bật orphanRemoval = true: gom các product bị gỡ vào 1 list tạm và gọi productRepository.deleteAll(removedProducts).
    //    b) THÊM MỚI hoặc CẬP NHẬT các product trong request.products():
    //       - Nếu item.id() == null => Product mới: tạo entity Product mới rồi gọi category.addProduct(newProduct)
    //         (nhờ CascadeType.MERGE / PERSIST, Hibernate tự INSERT).
    //       - Nếu item.id() != null => Product đã có trong category: tìm Product tương ứng theo id trong category.getProducts()
    //         và cập nhật lại name, price, status (nếu không tìm thấy id đó trong category -> ném RuntimeException).
    // 5. Gọi Category updated = categoryRepository.save(category);
    // 6. Map `updated` sang CategoryResponse và return.

    // TODO [Bước 5.4]: Implement deleteCategory(Long id) — [Yêu cầu 3: Xóa category nhưng KHÔNG ĐƯỢC XÓA product]
    // 1. Gắn @Transactional
    // 2. Kiểm tra category có tồn tại không:
    //    - Nếu !categoryRepository.existsById(id) -> ném RuntimeException("Không tìm thấy category").
    // 3. Gỡ liên kết Product khỏi Category rồi mới xóa Category (CHÚ Ý BẪY JPA!):
    //    - TRƯỜNG HỢP 1 (Bạn đang bật orphanRemoval = true ở Category.products):
    //      * KHÔNG gọi categoryRepository.delete(category) và KHÔNG gọi category.getProducts().clear()
    //        vì orphanRemoval = true sẽ tự động xóa luôn tất cả Product trong DB!
    //      * Làm đúng bằng 2 câu JPQL:
    //        (1) productRepository.detachProductsFromCategory(id);   // UPDATE products SET category_id = NULL WHERE category_id = ?
    //        (2) categoryRepository.deleteCategoryByIdOnly(id);      // DELETE FROM categorys WHERE id = ?
    //    - TRƯỜNG HỢP 2 (Bạn KHÔNG bật orphanRemoval = true ở Category.products):
    //      * Load category kèm products -> duyệt từng product gọi product.setCategory(null) -> category.getProducts().clear()
    //      * Gọi categoryRepository.delete(category) -> vì không có CascadeType.REMOVE và orphanRemoval=false nên Product được giữ lại!
    // 4. Mở console xem log SQL: phải thấy UPDATE products SET category_id = null và DELETE FROM categorys, TUYỆT ĐỐI KHÔNG có DELETE FROM products!

    // TODO [Bước 5.5]: (Khuyến khích) Implement getCategoryById(Long id), getAllCategories() (@Transactional(readOnly = true))
    // và viết 1 hàm private helper `toCategoryResponse(Category category)` để tái sử dụng cho gọn code.

}
