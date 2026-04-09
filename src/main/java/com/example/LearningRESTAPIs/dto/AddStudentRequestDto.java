package com.example.LearningRESTAPIs.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;  // ✅ Add this import
import lombok.AllArgsConstructor; // ✅ Add this import

@Data
@NoArgsConstructor  // ✅ Required by Jackson to parse JSON
@AllArgsConstructor // ✅ Good practice to have
public class AddStudentRequestDto {
    @NotBlank(message = "Name is Required")
    @Size(min = 3, max = 21, message = "Name should be ofn Length 3 to 21 characters")
    private String name;

    @Email
    @NotBlank(message = "Email is Required")
    private String email;
}