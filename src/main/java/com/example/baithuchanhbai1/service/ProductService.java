package com.example.baithuchanhbai1.service;

import com.example.baithuchanhbai1.entity.Product;
import com.example.baithuchanhbai1.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    @Transactional
    public void stockIn(String sku, int quantity, String username, String role) {
        int updated = productRepository.updateStockIn(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Product not found with SKU: " + sku);
        }
    }

    @Transactional
    public void stockOut(String sku, int quantity, String username, String role) {
        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Product not found with SKU: " + sku));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock for SKU: " + sku);
        }

        int updated = productRepository.updateStockOut(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Failed to update stock out for SKU: " + sku);
        }
    }

    public void deleteProduct(Long id, String username, String role) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with ID: " + id));
        productRepository.delete(product);
    }

    public Map<String, Object> inspectInventory(String username, String role) {
        Integer totalQuantity = productRepository.getTotalQuantity();
        Double totalValue = productRepository.getTotalValue();

        Map<String, Object> result = new HashMap<>();
        result.put("totalQuantity", totalQuantity != null ? totalQuantity : 0);
        result.put("totalValue", totalValue != null ? totalValue : 0.0);
        return result;
    }
}
