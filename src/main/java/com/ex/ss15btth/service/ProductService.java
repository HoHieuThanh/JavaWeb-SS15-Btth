package com.ex.ss15btth.service;

import com.ex.ss15btth.model.entity.Product;
import com.ex.ss15btth.model.projection.ProductSummary;
import com.ex.ss15btth.repository.ProductRepository;
import com.ex.ss15btth.specification.ProductSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getByCategory(String category) {
        return productRepository.findByCategoryAndStatus(category, true);
    }

    public Page<Product> getTopProducts(int page, int size) {

        if (page < 0) page = 0;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("price").descending()
        );

        return productRepository.findAllActiveProducts(pageable);
    }

    public List<ProductSummary> getMobileData() {
        return productRepository.getProductSummary();
    }

    public List<Product> search(
            String name,
            Double minPrice,
            Double maxPrice
    ) {

        if (minPrice != null && maxPrice != null && minPrice > maxPrice) {
            double temp = minPrice;
            minPrice = maxPrice;
            maxPrice = temp;
        }

        Specification<Product> spec =
                ProductSpecification.filter(name, minPrice, maxPrice);

        return productRepository.findAll(spec);
    }
}

