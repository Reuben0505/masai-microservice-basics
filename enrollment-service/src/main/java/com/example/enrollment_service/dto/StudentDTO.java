package com.example.enrollment_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDTO {
    private Long id;

    @NotBlank(message = "Name is required and cannot be empty")
    private String name;

    @NotNull(message = "Age is required and cannot be empty")
    private int age;

    private String course;

}
