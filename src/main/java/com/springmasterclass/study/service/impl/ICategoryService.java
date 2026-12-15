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




//        // Cách 2 : k dùng addProduct bên phía entity nữa
//        List<Product> productList = new ArrayList<>();
//
//        if (Objects.nonNull(request.products())) {
//            for (ProductRequest product : request.products()) {
//                Product pro = categoryMapper.toProductEntity(product);
//                pro.setCategory(category);
//                productList.add(pro);
//            }
//        }
//
//        category.setProducts(productList);
//
//        // Cách viết code gọn hơn :
/// /        category.setProducts(
/// /                request.products() == null
/// /                        ? new ArrayList<>()
/// /                        : request.products().stream()
/// /                        .map(categoryMapper::toProductEntity)
/// /                        .peek(product -> product.setCategory(category))
/// /                        .toList()
/// /        );
//        return categoryRepository.save(category);
//    }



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

    // TODO [GetID - Bước 4]: Implement getID(Long id) (nhớ đổi kiểu trả về thành CategoryResponse khớp với CategoryService)
    // 1. Gắn @Transactional(readOnly = true) cho tối ưu query chỉ đọc
    // 2. Gọi categoryRepository.findByIdWithProducts(id) (đã viết LEFT JOIN FETCH sẵn trong CategoryRepository để lấy luôn products trong 1 câu SQL, tránh N+1)
    // 3. Nếu không tìm thấy -> .orElseThrow(() -> new RuntimeException("Không tìm thấy category với id: " + id))
    // 4. Map entity vừa tìm được sang DTO bằng categoryMapper.toResponse(category) rồi return
    @Transactional(readOnly = true)
    @Override
    public CategoryResponse getID(Long id) {
        Category category = categoryRepository.findByIdWithProducts(id).orElseThrow(()-> new RuntimeException("Không tìm thấy category với id: \" + id"));
        return categoryMapper.toResponse(category);
    }

    // TODO [GetAll - Bước 4]: Implement getAll() (nhớ bỏ tham số CategoryRequest và đổi kiểu trả về thành List<CategoryResponse>)
    // 1. Gắn @Transactional(readOnly = true)
    // 2. Gọi List<Category> categories = categoryRepository.findAllWithProducts(); (tránh N+1 nhờ LEFT JOIN FETCH)
    // 3. Map từng Category sang CategoryResponse rồi return:
    //    - Cách 1: return categories.stream().map(categoryMapper::toResponse).toList();
    //    - Cách 2: return categoryMapper.toResponseList(categories); (nếu đã khai báo trong CategoryMapper)
    @Transactional(readOnly = true)
    @Override
    public List<CategoryResponse> getAll() {
        List<Category> categories = categoryRepository.findAllWithProducts();
        return categoryMapper.toResponseList(categories);
    }


}
