package com.site.librarymanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateBookRequest {
    @NotBlank(message="The tile was mandatory....")
    private String title;

    @NotBlank(message="The author was mandatory")
    private String author;

    @NotBlank(message = "The category was mandatory...")
    private String category;

    @NotBlank(message = "The isbn was must....")
    private String isbn;

    @NotNull(message="The price was must...")
    private Float price;

    private boolean available;
}
