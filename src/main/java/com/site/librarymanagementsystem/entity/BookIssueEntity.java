package com.site.librarymanagementsystem.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="book_issue")
public class BookIssueEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(name="issue_date")
    private Date issueDate;

    @Column(name="return_date")
    private Date returnDate;

    private String status;

    @JoinColumn(name="student_id")
    @ManyToOne
    @JsonIgnore
    private StudentEntity student;

    @JoinColumn(name="book_id")
    @ManyToOne
    @JsonIgnore
    private BookEntity book;
}
