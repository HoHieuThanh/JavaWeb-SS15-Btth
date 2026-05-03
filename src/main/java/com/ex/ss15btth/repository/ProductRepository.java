package com.ex.ss15btth.repository;


import com.ex.ss15btth.model.entity.Product;
import com.ex.ss15btth.model.projection.ProductSummary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>,
        JpaSpecificationExecutor<Product> {

    List<Product> findByCategoryAndStatus(String category, Boolean status);

    @Query("""
        SELECT p 
        FROM Product p 
        WHERE p.status = true
    """)
    Page<Product> findAllActiveProducts(Pageable pageable);

    @Query("""
        SELECT 
            p.productName AS productName, 
            p.price AS price 
        FROM Product p
        WHERE p.status = true
    """)
    List<ProductSummary> getProductSummary();

    @Query("""
        SELECT 
            p.productName AS productName, 
            p.price AS price 
        FROM Product p
        WHERE p.status = true
    """)
    Page<ProductSummary> getProductSummaryPage(Pageable pageable);

    @Query("""
        SELECT p FROM Product p
        WHERE (:name IS NULL OR p.productName LIKE %:name%)
        AND (:minPrice IS NULL OR p.price >= :minPrice)
        AND (:maxPrice IS NULL OR p.price <= :maxPrice)
    """)
    List<Product> searchProduct(
            @Param("name") String name,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice
    );

}

