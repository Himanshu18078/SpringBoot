package com.example.CRUDApplication.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateStudent {
    @NotBlank(message = "Name can't be empty")
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be 18 or above")
    private int age;

    @NotBlank(message = "Email Required")
    private String email;
}
