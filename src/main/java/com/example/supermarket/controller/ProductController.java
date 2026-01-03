package com.example.supermarket.controller;

import com.example.supermarket.model.Product;
import com.example.supermarket.repository.ProductRepository;
import com.example.supermarket.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository repo;
    private final ProductService service;

    // ✅ BOTH repo and service are declared here
    public ProductController(ProductRepository repo, ProductService service) {
        this.repo = repo;
        this.service = service;
    }

    // 🔹 ADD PRODUCT
    @PostMapping("/add")
    public Product addProduct(@RequestBody Product p) {
        return repo.save(p);
    }

    // 🔹 VIEW ALL PRODUCTS
    @GetMapping("/all")
    public List<Product> getAllProducts() {
        return repo.findAll();
    }

    // 🔹 SELL PRODUCT (BILLING)
    @PostMapping("/sell/{id}/{qty}")
    public double sellProduct(@PathVariable int id, @PathVariable int qty) {
        return service.sellProduct(id, qty);
    }
}
