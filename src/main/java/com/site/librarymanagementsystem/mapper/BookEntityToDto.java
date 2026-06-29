package com.site.librarymanagementsystem.mapper;

import com.site.librarymanagementsystem.dto.BookResponse;
import com.site.librarymanagementsystem.entity.BookEntity;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class BookEntityToDto {
    public BookResponse EntityToResponse(BookEntity book) {
        BookResponse response = new BookResponse();
        response.setTitle(book.getTitle());
        response.setAuthor(book.getAuthor());
        response.setCategory(book.getCategory());
        response.setIsbn(book.getIsbn());
        response.setPrice(book.getPrice());
        response.setAvailable(book.isAvailable());
        return response;
    }

    public List<BookResponse> EntityToResponse(List<BookEntity> books) {
        List<BookResponse> response = new ArrayList<BookResponse>();
        for(BookEntity book : books) {
            response.add(new BookResponse(book));
        }
        return response;
    }
}
