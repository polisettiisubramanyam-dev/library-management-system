package com.site.librarymanagementsystem.service;

import com.site.librarymanagementsystem.dto.IssueBookRequest;
import com.site.librarymanagementsystem.dto.IssueBookResponse;
import com.site.librarymanagementsystem.entity.BookIssueEntity;
import com.site.librarymanagementsystem.mapper.BookIssueDtoToEntity;
import com.site.librarymanagementsystem.mapper.BookIssueEntityToDto;
import com.site.librarymanagementsystem.repository.BookIssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookIssueService {

    @Autowired
    BookIssueRepository repository;

    @Autowired
    BookIssueDtoToEntity dtoToEntity;

    @Autowired
    BookIssueEntityToDto entityToDto;

    public IssueBookResponse issueBook(
            IssueBookRequest request) {
        BookIssueEntity entity = dtoToEntity.requestToEntity(request);
        entity.
    }
}
