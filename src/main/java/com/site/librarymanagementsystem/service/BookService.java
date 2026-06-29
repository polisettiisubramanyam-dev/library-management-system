package com.site.librarymanagementsystem.service;

import com.site.librarymanagementsystem.dto.BookResponse;
import com.site.librarymanagementsystem.dto.CreateBookRequest;
import com.site.librarymanagementsystem.dto.UpdateBookRequest;
import com.site.librarymanagementsystem.entity.BookEntity;
import com.site.librarymanagementsystem.exception.BookNotFoundException;
import com.site.librarymanagementsystem.mapper.BookDtoToEntity;
import com.site.librarymanagementsystem.mapper.BookEntityToDto;
import com.site.librarymanagementsystem.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    BookRepository repository;

    @Autowired
    BookDtoToEntity dtoToEntity;

    @Autowired
    BookEntityToDto entityToDto;

    public BookResponse createBook(
            CreateBookRequest request) {
        BookEntity entity = dtoToEntity.requestToEntity(request);
        repository.save(entity);
        BookResponse response = entityToDto.EntityToResponse(entity);
        return response;
    }


    public BookResponse findBookById(Long id) {
        Optional<BookEntity> entity = repository.findById(id);
        if(entity.isPresent()) {
            BookEntity book = entity.get();
            return entityToDto.EntityToResponse(book);
        } else {
            throw new BookNotFoundException("The book was not Found to fetch..");
        }
    }

    public BookResponse updateById(
            Long id, UpdateBookRequest request) {
        Optional<BookEntity> entity = repository.findById(id);
        if(entity.isPresent()) {
            BookEntity book = entity.get();
            book.setTitle(request.getTitle());
            book.setAuthor(request.getAuthor());
            book.setCategory(request.getCategory());
            book.setPrice(request.getPrice());
            book.setAvailable(request.isAvailable());
            repository.save(book);
            return entityToDto.EntityToResponse(book);
        } else {
            throw new BookNotFoundException("The book was not exist in db with given id to update..");
        }
    }

    public String deleteById(Long id) {
        Optional<BookEntity> entity = repository.findById(id);
        if(entity.isPresent()) {
            repository.deleteById(id);
            return "The record was successfully removed from DB..";
        } else {
            throw new BookNotFoundException("The book was not found to delete...");
        }
    }

    public List<BookResponse> findByTitle(String title) {
        List<BookEntity> list = repository.findByTitle(title);
        List<BookResponse> response = entityToDto.EntityToResponse(list);
        return  response;
    }

    public List<BookResponse> findByAuthor(String author) {
        List<BookEntity> list = repository.findByAuthor(author);
        List<BookResponse> responses = entityToDto.EntityToResponse(list);
        return responses;
    }

    public List<BookResponse> findByCategory(String category) {
        List<BookEntity> list = repository.findByCategory(category);
        List<BookResponse> responses = entityToDto.EntityToResponse(list);
        return  responses;
    }
}
