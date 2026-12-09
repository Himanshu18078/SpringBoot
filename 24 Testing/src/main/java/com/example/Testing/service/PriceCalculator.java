package com.example.Testing.service;

import org.springframework.stereotype.Service;

@Service
public class PriceCalculator {

    public int calculatePrice(int price , int discount){
        if (price < 0){
            throw new IllegalArgumentException("Price can not be negative");
        }
        if (discount<0 || discount > 100){
            throw new IllegalArgumentException("Discount should be within 0 to 100");
        }
        return price - (price * discount)/100;
    }
}
