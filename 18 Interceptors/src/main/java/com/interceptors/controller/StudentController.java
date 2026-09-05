package com.interceptors.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    @PostMapping("/create")
    public ResponseEntity<String> createStudent(){
        System.out.println("Controller called");
        return ResponseEntity.status(HttpStatus.OK).body("Student Created");
    }
}
