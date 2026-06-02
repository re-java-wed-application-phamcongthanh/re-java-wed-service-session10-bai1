package com.example.baithuchanhbai1.controller;

import com.example.baithuchanhbai1.dto.StockRequestDTO;
import com.example.baithuchanhbai1.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request) {
        
        productService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Stock in successful");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request) {
        
        productService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Stock out successful");
    }

    @GetMapping("/inspect")
    public ResponseEntity<Map<String, Object>> inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {
        
        Map<String, Object> result = productService.inspectInventory(username, role);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable Long id) {
        
        productService.deleteProduct(id, username, role);
        return ResponseEntity.ok("Product deleted successfully");
    }
}
