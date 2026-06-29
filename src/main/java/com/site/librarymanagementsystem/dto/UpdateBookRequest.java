package com.site.librarymanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateBookRequest {

    @NotBlank(message="The title is must to update.")
    private String title;

    @NotBlank(message = "The authro name is must to update.")
    private String author;

    @NotBlank(message = "The category is must to update.")
    private String category;

    @NotBlank(message = "The isbn is must to update.")
    private String isbn;

    @NotNull(message = "The price is must to update...")
    private Float price;

    private boolean available;
}
