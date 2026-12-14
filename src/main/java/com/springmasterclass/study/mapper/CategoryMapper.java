package com.springmasterclass.study.mapper;

import com.springmasterclass.study.dto.record.CategoryRequest;
import com.springmasterclass.study.dto.record.CategoryResponse;
import com.springmasterclass.study.dto.record.ProductRequest;
import com.springmasterclass.study.dto.record.ProductResponse;
import com.springmasterclass.study.entity.product.Category;
import com.springmasterclass.study.entity.product.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

// TODO [GetID & GetAll - Bước 1]: Thêm `uses = ProductMapper.class` vào @Mapper để MapStruct tự biết map List<Product> -> List<ProductResponse>:
// @Mapper(componentModel = MappingConstants.ComponentModel.SPRING, uses = ProductMapper.class)
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {

    @Mapping(target = "products" , ignore = true)
    Category toEntity(CategoryRequest request);

    ProductRequest toProductDto(Product product);

    @Mapping(source = "category.name", target = "category")
    ProductResponse toProductResponse(Product product);

    Product toProductEntity(ProductRequest productRequest);

    CategoryResponse toResponse(Category category);

    List<CategoryResponse> toResponseList(List<Category> categories);
}
