package com.example.baithuchanhbai1.repository;

import com.example.baithuchanhbai1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :qty WHERE p.sku = :sku")
    int updateStockIn(@Param("sku") String sku, @Param("qty") int qty);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :qty WHERE p.sku = :sku")
    int updateStockOut(@Param("sku") String sku, @Param("qty") int qty);

    @Query("SELECT SUM(p.quantity) FROM Product p")
    Integer getTotalQuantity();

    @Query("SELECT SUM(p.quantity * p.price) FROM Product p")
    Double getTotalValue();
}
