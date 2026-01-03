package com.example.supermarket;

import com.example.supermarket.model.Product;
import com.example.supermarket.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProductRepositoryTest {

    @Autowired
    private ProductRepository repo;

    @Test
    void testAddProduct() {

        Product p = new Product();
        p.setName("Sugar");
        p.setPrice(45);
        p.setQuantity(5);

        Product saved = repo.save(p);

        assertNotNull(saved.getId());
        assertEquals("Sugar", saved.getName());
        assertEquals(45, saved.getPrice());
        assertEquals(5, saved.getQuantity());
    }
}
