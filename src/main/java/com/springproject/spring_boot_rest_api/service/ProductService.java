package com.springproject.spring_boot_rest_api.service;

import com.springproject.spring_boot_rest_api.model.Product;
import com.springproject.spring_boot_rest_api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public List<Product>getAllProducts(){
        return productRepository.findAll();
    }

    public Optional<Product>getProductByID(Long id){
        return productRepository.findById(id);
    }

    public List<Product>getProductByCategory(String categoryName){
        return productRepository.findByCategory(categoryName);
    }

    public List<Product>getProductByLessThanEqual(Double price){
        return productRepository.findByPriceLessThanEqual(price);
    }

    public List<Product>getProductByProductName(String name){
        return productRepository.findByNameContaining(name);
    }

    public Product saveProduct(Product product){
        return productRepository.save(product);
    }

    public void deleteProduct(Product product){
        productRepository.delete(product);
    }

}
