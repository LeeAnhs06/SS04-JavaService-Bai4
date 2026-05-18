package org.example.ss04javaservicebai4.controller;


import org.example.ss04javaservicebai4.model.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private static final List<Product> mockDatabase = new ArrayList<>();

    static {
        mockDatabase.add(new Product("P001", "Bàn phím cơ", 1250000, 50));
        mockDatabase.add(new Product("P002", "Chuột không dây", 650000, 100));
    }

    @PutMapping("/{productId}")
    public ResponseEntity<?> updateProduct(@PathVariable String productId, @RequestBody Product updatedProduct) {
        Optional<Product> existingProductOpt = mockDatabase.stream()
                .filter(p -> p.getProductId().equalsIgnoreCase(productId))
                .findFirst();

        if (existingProductOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không tìm thấy sản phẩm với ID: " + productId);
        }

        Product product = existingProductOpt.get();
        product.setName(updatedProduct.getName());
        product.setPrice(updatedProduct.getPrice());
        product.setStock(updatedProduct.getStock());

        return ResponseEntity.ok(product);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(@PathVariable String productId) {
        Optional<Product> productToDeleteOpt = mockDatabase.stream()
                .filter(p -> p.getProductId().equalsIgnoreCase(productId))
                .findFirst();

        if (productToDeleteOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Lỗi: Không thể xóa dữ liệu. Không tìm thấy ID: " + productId);
        }

        mockDatabase.remove(productToDeleteOpt.get());

        return ResponseEntity.ok("Xóa thành công sản phẩm có ID: " + productId);
    }
}