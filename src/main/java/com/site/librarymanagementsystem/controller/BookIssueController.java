package com.site.librarymanagementsystem.controller;

import com.site.librarymanagementsystem.dto.IssueBookRequest;
import com.site.librarymanagementsystem.dto.IssueBookResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bookissue")
public class BookIssueController {

//    Issue Book
//    Return Book
//    Get all books issued by a student
//    Get issue history of a book
//
//    Check if the student exists.
//            Check if the book exists.
//            Check if at least one copy is available.
//    Create an Issue/Borrow record.
//    Decrease available copies.

    @PostMapping
    public IssueBookResponse issueBook(@RequestBody IssueBookRequest) {

    }
}
