package com.example.supermarket.service;

import com.example.supermarket.model.Product;
import com.example.supermarket.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.supermarket.exception.ProductNotFoundException;
import com.example.supermarket.exception.InvalidQuantityException;


@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public double sellProduct(int id, int qty) {

        Product product = repo.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));

        if (qty <= 0) {
            throw new InvalidQuantityException("Quantity must be positive");
        }

        if (qty > product.getQuantity()) {
            throw new InvalidQuantityException("Insufficient stock");
        }

        product.setQuantity(product.getQuantity() - qty);
        repo.save(product);

        return product.getPrice() * qty;
    }

}
