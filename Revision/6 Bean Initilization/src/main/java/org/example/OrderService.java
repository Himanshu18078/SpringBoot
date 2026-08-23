package org.example;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Lazy
@Scope("prototype")
public class OrderService {
    public OrderService(){
        System.out.println("Order Service Created");
    }
}
