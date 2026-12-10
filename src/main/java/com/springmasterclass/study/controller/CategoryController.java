package com.springmasterclass.study.controller;

import com.springmasterclass.study.common.BassController;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/categories")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class CategoryController extends BassController {

    // TODO [Bước 6.1]: Inject CategoryService:
    // CategoryService categoryService;

    // TODO [Bước 6.2]: Tạo API tạo Category kèm danh sách Product mới (Yêu cầu 1)
    // - @PostMapping
    // - Nhận @Valid @RequestBody CategoryRequest request
    // - Gọi categoryService.createCategory(request) và trả về createSuccessResponse(...)

    // TODO [Bước 6.3]: Tạo API cập nhật Category (thêm product mới, cập nhật product cũ, xóa product khỏi list & DB) (Yêu cầu 2)
    // - @PutMapping("/{id}")
    // - Nhận @PathVariable Long id và @Valid @RequestBody CategoryRequest request
    // - Gọi categoryService.updateCategory(id, request) và trả về createSuccessResponse(...)

    // TODO [Bước 6.4]: Tạo API xóa Category nhưng giữ nguyên các Product trong DB (Yêu cầu 3)
    // - @DeleteMapping("/{id}")
    // - Nhận @PathVariable Long id
    // - Gọi categoryService.deleteCategory(id) và trả về createSuccessResponse("Xóa category thành công")

    // TODO [Bước 6.5]: (Khuyến khích) Tạo thêm API GET để kiểm tra dữ liệu trên Postman:
    // - @GetMapping("/{id}") -> getCategoryById(@PathVariable Long id)
    // - @GetMapping -> getAllCategories()

}
