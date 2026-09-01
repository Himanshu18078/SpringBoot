package com.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class DemoController {
    private String message = "Hello , How are you";
    @GetMapping("/greet")
    public String greet(){
        return message;
    }
}
