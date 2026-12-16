package com.springmasterclass.study.service.impl;


import com.springmasterclass.study.dto.record.CategoryRequest;
import com.springmasterclass.study.dto.record.CategoryResponse;
import com.springmasterclass.study.dto.record.ProductRequest;
import com.springmasterclass.study.entity.product.Category;
import com.springmasterclass.study.entity.product.Product;
import com.springmasterclass.study.mapper.CategoryMapper;
import com.springmasterclass.study.repository.CategoryRepository;
import com.springmasterclass.study.repository.ProductRepository;
import com.springmasterclass.study.service.CategoryService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;


@Service
@RequiredArgsConstructor
@Transactional
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class ICategoryService implements CategoryService {

    ProductRepository productRepository;
    CategoryRepository categoryRepository;
    CategoryMapper categoryMapper;

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        Category category = categoryMapper.toEntity(request);
//        Cách 1 : gọi hàm addproduct có để add liên kết 2 chiều
        if (Objects.nonNull(request.products())){
            for(ProductRequest product : request.products()){
                Product pro = categoryMapper.toProductEntity(product);
                category.addProduct(pro);
            }
        }
        Category saved = categoryRepository.save(category);
        return categoryMapper.toResponse(saved);
        }
    // Cập nhật Category
    @Override
    public CategoryResponse updateCategory(Long carId, CategoryRequest request) {
            Category category = categoryRepository.findById(carId).orElseThrow(() -> new RuntimeException("Category not found"));

            category.setName(request.name());

            // Lấy tất cả ID của những Product có trong request mới, bỏ qua các Product chưa có ID
        List<Long>  newProducstsIds = Objects.nonNull(request.products())
                ? request.products().stream().map(ProductRequest::id).filter(Objects::nonNull).toList()
                : List.of();

        // Xoá các product mà không còn nằm trong thằng dto hay request mới nữa
        //Nếu ID Product hiện tại không nằm trong danh sách ID mới thì xóa Product đó.
        category.getProducts().removeIf(product -> !newProducstsIds.contains(product.getId()));

        // Thêm và cập nhật product mới
        if (Objects.nonNull(request.products())){
            for(ProductRequest pDto : request.products()){
               if(pDto.id() == null){
                    Product newProduct = categoryMapper.toProductEntity(pDto);
                    category.addProduct(newProduct);
               }else {
                   Product existing = category.getProducts().stream()
                           .filter(product -> product.getId().equals(pDto.id()))
                           .findFirst()
                           .orElse(null);
                   if(existing != null){
                       existing.setName(pDto.name());
                       existing.setPrice(pDto.price());
                   }
               }
            }
        }
        Category saved = categoryRepository.saveAndFlush(category);
        return categoryMapper.toResponse(saved);
    }

    @Override
    public void deleteCategory(Long carId) {
        Category category = categoryRepository.findById(carId).orElseThrow(()-> new RuntimeException("Không tìm thấy category"));
        categoryRepository.delete(category);

    }

    @Transactional(readOnly = true)
    @Override
    public CategoryResponse getID(Long id) {
        Category category = categoryRepository.findByIdWithProducts(id).orElseThrow(()-> new RuntimeException("Không tìm thấy category với id: \" + id"));
        return categoryMapper.toResponse(category);
    }

    @Transactional(readOnly = true)
    @Override
    public List<CategoryResponse> getAll() {
        List<Category> categories = categoryRepository.findAllWithProducts();
        return categoryMapper.toResponseList(categories);
    }


}
