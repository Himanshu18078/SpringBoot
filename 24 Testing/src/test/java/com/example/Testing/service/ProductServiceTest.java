package com.example.Testing.service;

import com.example.Testing.entity.Product;
import com.example.Testing.repository.ProductRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;


import java.util.Optional;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    void shouldReturnProductWhenProductExists(){
        //Arrangement
        Product product = new Product(1L , "Laptop" , 50000  , 10);
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        //ACT
        Product actualResult = productService.getProduct(1L);

        //Assert
        assertEquals(1L , actualResult.getId());
        assertEquals("Laptop",actualResult.getName());
    };
}
