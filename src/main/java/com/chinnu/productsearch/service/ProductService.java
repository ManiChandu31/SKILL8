package com.chinnu.productsearch.service;

import com.chinnu.productsearch.entity.Product;
import com.chinnu.productsearch.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    // Save product
    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    // Get by category
    public List<Product> getProductsByCategory(String category) {
        return repository.findByCategory(category);
    }

    // Get by price range
    public List<Product> getProductsByPriceRange(double min, double max) {
        return repository.findByPriceBetween(min, max);
    }

    // Sort by price
    public List<Product> getSortedProducts() {
        return repository.sortByPrice();
    }

    // Expensive products
    public List<Product> getExpensiveProducts(double price) {
        return repository.findExpensiveProducts(price);
    }
}