package com.site.librarymanagementsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueBookResponse {
    private Long issueId;
    private Long studentId;
    private String studentName;
    private String bookTitle;
    private Date issueDate;
    private Date returnDate;
    private String status;
}
