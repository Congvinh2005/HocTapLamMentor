package com.springmasterclass.study.controller;

import com.springmasterclass.study.common.ApiResponse;
import com.springmasterclass.study.common.BassController;
import com.springmasterclass.study.dto.record.CategoryRequest;
import com.springmasterclass.study.dto.record.CategoryResponse;
import com.springmasterclass.study.entity.Category;
import com.springmasterclass.study.service.CategoryService;
import com.springmasterclass.study.service.impl.ICategoryService;
import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class CategoryController extends BassController {


    ICategoryService categoryService;

    @PostMapping
    public ResponseEntity<ApiResponse<Category>> createCategory(@Valid @RequestBody CategoryRequest request){
        Category create = categoryService.createCategory(request);
        return new ResponseEntity<>(createSuccessResponse(create), HttpStatus.CREATED);
    }

//
//    @PutMapping("/{id}")
//    public ResponseEntity<ApiResponse<CategoryResponse>> updateCategory(@PathVariable Long id, @RequestBody CategoryRequest request){
//        CategoryResponse update = categoryService.updateCategory(id,request);
//        return  ResponseEntity.ok(createSuccessResponse(update));
//
//    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> updateCategory(@PathVariable Long id, @Valid @RequestBody CategoryRequest request) {
        CategoryResponse update = categoryService.updateCategory(id, request);
        return ResponseEntity.ok(createSuccessResponse(update));
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
        return  ResponseEntity.ok(createSuccessResponse("Create a new user successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CategoryResponse>> getIdCategory(@PathVariable Long id){
        CategoryResponse result= categoryService.getID(id);
        return  ResponseEntity.ok(createSuccessResponse(result));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CategoryResponse>>> getAllCategory(){
        List<CategoryResponse> danhsach = categoryService.getAll();
        return ResponseEntity.ok(createSuccessResponse(danhsach));
    }

}
