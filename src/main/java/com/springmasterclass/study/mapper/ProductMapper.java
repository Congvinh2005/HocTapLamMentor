package com.springmasterclass.study.mapper;


import com.springmasterclass.study.dto.record.ProductResponse;
import com.springmasterclass.study.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // TODO [Bước 1.5]: Sau khi đổi Product.category từ String sang Entity Category, thêm annotation bên trên method này:
    // @Mapping(source = "category.name", target = "category")
    // (MapStruct tự xử lý null-safe nếu product.getCategory() == null sau khi xóa Category).
    ProductResponse toResponse (Product product);

}
