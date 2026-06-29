package com.site.librarymanagementsystem.mapper;

import com.site.librarymanagementsystem.dto.IssueBookResponse;
import com.site.librarymanagementsystem.entity.BookIssueEntity;
import com.site.librarymanagementsystem.entity.BookIssueEntity;
import org.springframework.stereotype.Component;

@Component
public class BookIssueEntityToDto {
    public IssueBookResponse entityToResponse(
            BookIssueEntity entity) {
        IssueBookResponse response = new IssueBookResponse();
        response.setIssueId(entity.getId());
        response.setStudentName(entity.getStudent().getUser().getUserName());
        response.setIssueId(entity.getStudent().getId());
        response.setBookTitle(entity.getBook().getTitle());
        response.setIssueDate(entity.getIssueDate());
        response.setReturnDate(entity.getReturnDate());
        response.setStudentName(entity.getStatus());
        return response;

    }
}
