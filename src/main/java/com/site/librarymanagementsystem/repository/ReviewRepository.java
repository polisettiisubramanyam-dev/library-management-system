package com.site.librarymanagementsystem.repository;

import com.site.librarymanagementsystem.entity.ReviewEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<ReviewEntity, Long> {
}
