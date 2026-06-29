package com.site.librarymanagementsystem.controller;


import com.site.librarymanagementsystem.dto.BookResponse;
import com.site.librarymanagementsystem.dto.CreateBookRequest;
import com.site.librarymanagementsystem.dto.UpdateBookRequest;
import com.site.librarymanagementsystem.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public ResponseEntity<BookResponse> createBook(
            @Valid  @RequestBody CreateBookRequest request) {
        BookResponse response = service.createBook(request);
        return ResponseEntity.ok(response);
    }


    @GetMapping("/{id}")
    public ResponseEntity<BookResponse> findBookById(
            @PathVariable Long id) {
        BookResponse response = service.findBookById(id);
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> updateById(
            @PathVariable Long id,
            @Valid @RequestBody UpdateBookRequest request) {
            BookResponse response = service.updateById(id, request);
            return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id) {
        return ResponseEntity.ok(service.deleteById(id));
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<List<BookResponse>> findByTitle(
            @PathVariable String title) {
        List<BookResponse> books = service.findByTitle(title);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/author/{author}")
    public ResponseEntity<List<BookResponse>> findByAuthor(
            @PathVariable String author) {
        List<BookResponse> books = service.findByAuthor(author);
        return ResponseEntity.ok(books);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<BookResponse>> findByCategory(
            @PathVariable String category) {
        List<BookResponse> books = service.findByCategory(category);
        return ResponseEntity.ok(books);
    }
}


