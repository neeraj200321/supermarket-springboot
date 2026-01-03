package com.example.supermarket;

import com.example.supermarket.model.Product;
import com.example.supermarket.repository.ProductRepository;
import com.example.supermarket.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProductServiceTest {

    @Autowired
    private ProductService service;

    @Autowired
    private ProductRepository repo;

    @Test
    void testSellProduct() {

        // 1️⃣ Arrange (prepare data)
        Product p = new Product();
        p.setName("Oil");
        p.setPrice(150);
        p.setQuantity(10);

        Product saved = repo.save(p);

        // 2️⃣ Act (call business logic)
        double bill = service.sellProduct(saved.getId(), 2);

        // 3️⃣ Assert (verify result)
        assertEquals(300, bill);
    }
}
