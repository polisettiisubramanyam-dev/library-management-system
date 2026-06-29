package com.site.librarymanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "The userName must to register..")
    private String userName;

    @NotBlank(message = "The password must to register..")
    private String password;

    @NotBlank(message = "The role must to register...")
    private String role;
}
