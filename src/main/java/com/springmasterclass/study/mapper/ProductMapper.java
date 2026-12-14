package com.springmasterclass.study.mapper;


import com.springmasterclass.study.dto.record.ProductResponse;
import com.springmasterclass.study.entity.product.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(source = "category.name", target = "category")
    ProductResponse toResponse (Product product);

}
