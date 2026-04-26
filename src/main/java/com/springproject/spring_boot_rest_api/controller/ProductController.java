package com.springproject.spring_boot_rest_api.controller;

import com.springproject.spring_boot_rest_api.model.Product;
import com.springproject.spring_boot_rest_api.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private  final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product>getProductByID(@PathVariable Long id){
        Product product = productService.getProductByID(id)
                .orElseThrow(
                        () -> new RuntimeException("Product Not Found")
                );
        return ResponseEntity.ok(product);
    }
    @GetMapping("/category/{categoryName}")
    public  ResponseEntity<List<Product>> getProductsByCategory(
        @PathVariable String categoryName
    ){
            return ResponseEntity.ok(productService.getProductByCategory(categoryName));
}
        @GetMapping("/price/{maxPrice}")
        public ResponseEntity<List<Product>>getProductByMaxPrice(
                @PathVariable Double maxPrice){
        return ResponseEntity.ok(
                productService.getProductByLessThanEqual(maxPrice)
        );
        }
    @GetMapping("/search")
    public ResponseEntity<List<Product>>searchProduct(@RequestParam String name){
        return ResponseEntity.ok(
                productService.getProductByProductName(name)
                );
    }

    //add new product
    @PostMapping
    public ResponseEntity<Product>createProduct(@RequestBody Product product){
        Product newProduct = productService.saveProduct(product);
        return new ResponseEntity<>(newProduct, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
        @PathVariable Long id,
        @RequestBody Product product
    ){
        Product productToUpdate = productService.getProductByID(id).orElseThrow(
                () -> new RuntimeException("Product Not Found")
        );
        //update product
        productToUpdate.setName(product.getName());
        productToUpdate.setDescription(product.getDescription());
        productToUpdate.setPrice(productToUpdate.getPrice());
        productToUpdate.setCategory(product.getCategory());

        Product updatedProduct = productService.saveProduct(productToUpdate);
                return new ResponseEntity<>(updatedProduct,HttpStatus.OK);
    }
        //delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id){
        Product productToDelete = productService.getProductByID(id)
                .orElseThrow(
                        ()-> new RuntimeException("Product not found")
                );
        productService.deleteProduct(productToDelete);
        return ResponseEntity.ok("Product Deleted");
    }
}