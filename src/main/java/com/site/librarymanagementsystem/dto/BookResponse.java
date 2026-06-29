package com.site.librarymanagementsystem.dto;

import com.site.librarymanagementsystem.entity.BookEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookResponse {

    private String title;

    private String author;

    private String category;

    private String isbn;

    private Float price;

    private boolean available;

    public BookResponse(BookEntity entity){
        this.title=entity.getTitle();
        this.author=entity.getAuthor();
        this.category=entity.getCategory();
        this.isbn=entity.getIsbn();
        this.price=entity.getPrice();
        this.available=entity.isAvailable();
    }
}
