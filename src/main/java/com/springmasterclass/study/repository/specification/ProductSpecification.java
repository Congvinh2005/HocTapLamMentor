package com.springmasterclass.study.repository.specification;

import com.springmasterclass.study.entity.product.Product;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


public class ProductSpecification {
    public static Specification <Product> filterProducts(String name , BigDecimal price, String category){
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if(StringUtils.hasText(name)){
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + name.toLowerCase() + "%"));
            }
            if(StringUtils.hasText(category)){
                // TODO [Bước 1.5]: Sau khi đổi Product.category sang Entity Category, sửa root.get("category") thành root.get("category").get("name")
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("category").get("name")), "%" + category.toLowerCase() + "%"));
            }


            if(price != null){
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), price));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
