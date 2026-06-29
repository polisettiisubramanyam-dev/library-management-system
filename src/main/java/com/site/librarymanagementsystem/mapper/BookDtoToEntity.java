package com.site.librarymanagementsystem.mapper;

import com.site.librarymanagementsystem.dto.CreateBookRequest;
import com.site.librarymanagementsystem.entity.BookEntity;
import org.springframework.stereotype.Component;

@Component
public class BookDtoToEntity {
    public BookEntity requestToEntity(CreateBookRequest request) {
        BookEntity book = new BookEntity();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setCategory(request.getCategory());
        book.setIsbn(request.getIsbn());
        book.setPrice(request.getPrice());
        book.setAvailable(request.isAvailable());
        return book;
    }
}
