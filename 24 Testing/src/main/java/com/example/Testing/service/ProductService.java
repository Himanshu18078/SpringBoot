package com.example.Testing.service;

import com.example.Testing.entity.Product;
import com.example.Testing.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }
    public Product getProduct(Long id){
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found : " + id));
    }
    public Product createProduct(Product product){
        boolean alreadyExist = productRepository.existsByName(product.getName());
        if (alreadyExist){
            throw new IllegalArgumentException("Product already exists");
        }
        return productRepository.save(product);
    }
}
