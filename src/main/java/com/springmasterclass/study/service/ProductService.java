package com.springmasterclass.study.service;


import com.springmasterclass.study.dto.record.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public interface ProductService {
    Page<ProductResponse> getAllProduct(String name, String category, BigDecimal price, Pageable pageable);
}
