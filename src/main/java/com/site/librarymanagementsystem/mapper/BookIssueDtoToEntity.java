package com.site.librarymanagementsystem.mapper;

import com.site.librarymanagementsystem.dto.IssueBookRequest;
import com.site.librarymanagementsystem.entity.BookIssueEntity;
import org.springframework.stereotype.Component;


@Component
public class BookIssueDtoToEntity {
    public BookIssueEntity requestToEntity(
            IssueBookRequest request) {
        BookIssueEntity entity = new BookIssueEntity();
        entity.getStudent().setId(request.getStudentId());
        entity.getBook().setId(request.getBookId());
       return entity;
    }
}
