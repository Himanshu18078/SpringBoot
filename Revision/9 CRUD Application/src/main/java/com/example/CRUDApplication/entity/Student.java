package com.example.CRUDApplication.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name can't be empty")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be 18 or above")
    private int age;

    @NotBlank(message = "Email Required")
    private String email;

    @NotNull(message = "Roll Number Required")  // ✅ Changed from @NotBlank
    @Min(value = 1, message = "Roll number must be positive")
    private int rollNumber;

    @NotBlank(message = "Subject Required")
    private String subject;
}