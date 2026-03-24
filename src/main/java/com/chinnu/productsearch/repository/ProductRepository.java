package com.chinnu.productsearch.repository;

import com.chinnu.productsearch.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    // ✅ Derived Query Methods
    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min, double max);

    // ✅ JPQL Queries

    // Sort by price
    @Query("SELECT p FROM Product p ORDER BY p.price ASC")
    List<Product> sortByPrice();

    // Fetch products above a price
    @Query("SELECT p FROM Product p WHERE p.price > :price")
    List<Product> findExpensiveProducts(@Param("price") double price);

    // Fetch by category using JPQL
    @Query("SELECT p FROM Product p WHERE p.category = :category")
    List<Product> getByCategory(@Param("category") String category);
}