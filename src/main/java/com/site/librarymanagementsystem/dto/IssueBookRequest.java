package com.site.librarymanagementsystem.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class IssueBookRequest {
    @NotNull(message = "The studentId is must..")
    private Long studentId;

    @NotNull(message = "The book id is must..")
    private Long bookId;
}
