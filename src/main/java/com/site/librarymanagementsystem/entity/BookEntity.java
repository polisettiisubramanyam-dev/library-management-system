package com.site.librarymanagementsystem.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="book")
public class BookEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String author;

    private String category;

    private String isbn;

    private Float price;

    private boolean available;

    @OneToMany(mappedBy = "book",cascade = CascadeType.ALL)
    List<BookIssueEntity> bookIssues;

    @OneToMany(mappedBy = "book",cascade = CascadeType.ALL)
    List<ReviewEntity> reviews;
}
