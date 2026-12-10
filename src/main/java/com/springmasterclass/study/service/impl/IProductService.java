package com.springmasterclass.study.service.impl;

import com.springmasterclass.study.dto.record.ProductResponse;
import com.springmasterclass.study.entity.Product;
import com.springmasterclass.study.mapper.ProductMapper;
import com.springmasterclass.study.repository.ProductRepository;
import com.springmasterclass.study.repository.specification.ProductSpecification;
import com.springmasterclass.study.service.ProductService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class IProductService implements ProductService {

    ProductRepository productRepository;
    ProductMapper productMapper;


    @Override
    public Page<ProductResponse> getAllProduct(String name, String category, BigDecimal price, Pageable pageable) {
//        Page<Product> products = productRepository.findAll(pageable);

        //Custom query to get only active products

        Page<Product> products = productRepository.findActiveByCategory(category, pageable);

        //Jpa Specification to filter by name and category
//        Page<Product> products = productRepository.findAll(
//                ProductSpecification.filterProducts(name, price, category), pageable);

        return products.map(productMapper::toResponse);
    }
}
