package com.springmasterclass.study.repository;

import com.springmasterclass.study.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    @Query("SELECT p FROM Product p WHERE p.category.name = :category AND p.status = 'Active'")
    Page<Product> findActiveByCategory(@Param("category") String category, Pageable pageable);


    @Modifying
    @Query("UPDATE Product p set p.category = null WHERE p.category.id = :categoryId")
    void detachProductsFromCategory(@Param("categoryId") Long categoryId);
}
