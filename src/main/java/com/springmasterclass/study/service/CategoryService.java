package com.springmasterclass.study.service;

import com.springmasterclass.study.dto.record.CategoryRequest;
import com.springmasterclass.study.dto.record.CategoryResponse;
import com.springmasterclass.study.entity.product.Category;

import java.util.List;


public interface CategoryService {

    Category createCategory(CategoryRequest request);

    CategoryResponse updateCategory(Long carId, CategoryRequest request);

    void deleteCategory(Long id );

    CategoryResponse getID(Long id);

     List<CategoryResponse>  getAll();
}