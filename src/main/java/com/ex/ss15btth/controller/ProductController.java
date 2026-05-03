package com.ex.ss15btth.controller;

import com.ex.ss15btth.model.entity.Product;
import com.ex.ss15btth.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public String getProducts(
            @RequestParam(defaultValue = "0") int page,
            Model model
    ) {

        try {
            Page<Product> data = productService.getTopProducts(page, 10);

            model.addAttribute("products", data.getContent());
            model.addAttribute("totalPages", data.getTotalPages());

        } catch (Exception e) {
            model.addAttribute("error", "Không thể tải sản phẩm");
        }

        return "product-list";
    }
}

