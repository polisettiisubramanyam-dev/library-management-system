package com.site.librarymanagementsystem.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="review")
public class ReviewEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private Integer rating;

    private String comment;

    @JoinColumn(name="student_id")
    @ManyToOne
    @JsonIgnore
    StudentEntity student;

    @JoinColumn(name="book_id")
    @ManyToOne
    @JsonIgnore
    private BookEntity book;
}
