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
@Table(name="student")
public class StudentEntity {



    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    private String college;

    private String branch;

    private Integer year;

    @Column(name="phone")
    private Long phoneNumber;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name="user_id")
    UserEntity user;

    @OneToMany(mappedBy="student", cascade = CascadeType.ALL)
    List<BookIssueEntity> bookissue;

    @OneToMany(mappedBy = "student", cascade = CascadeType.ALL)
    List<ReviewEntity> reviews;

}
