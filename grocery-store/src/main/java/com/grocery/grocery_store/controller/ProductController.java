package com.grocery.grocery_store.controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.grocery.grocery_store.model.Product;

@RestController
public class ProductController {

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return Arrays.asList(
                new Product(1L, "Rice", 10.5),
                new Product(2L, "Milk", 3.25),
                new Product(3L, "Bread", 2.0)
        );
    }
}
