package com.site.librarymanagementsystem.repository;

import com.site.librarymanagementsystem.entity.BookIssueEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookIssueRepository extends JpaRepository<BookIssueEntity,Long> {
}
