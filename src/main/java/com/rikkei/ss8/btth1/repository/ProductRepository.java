package com.rikkei.ss8.btth1.repository;

import com.rikkei.ss8.btth1.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {
    Optional<Product> findBySku(String sku);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity + :quantity where p.sku = :sku")
    int stockIn(@Param("sku") String sku, @Param("quantity") int quantity);

    @Modifying
    @Transactional
    @Query("update Product p set p.quantity = p.quantity - :quantity where p.sku = :sku and p.quantity >= :quantity")
    int stockOut(@Param("sku") String sku, @Param("quantity") int quantity);

    @Query("select coalesce(sum(p.quantity), 0) from Product p")
    long sumQuantity();

    @Query("select coalesce(sum(p.quantity * p.price), 0) from Product p")
    double sumInventoryValue();
}

