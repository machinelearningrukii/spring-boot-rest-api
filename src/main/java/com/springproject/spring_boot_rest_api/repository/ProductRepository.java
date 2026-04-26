package com.springproject.spring_boot_rest_api.repository;

import com.springproject.spring_boot_rest_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // Matches 'private String category'
    List<Product> findByCategory(String category);

    // Matches 'private Double price'
    List<Product> findByPriceLessThanEqual(Double maxPrice);

    // Matches 'private String name'
    // Use 'Containing' if you want to search for partial names (like a search bar)
    List<Product> findByNameContaining(String name);
}