package com.site.librarymanagementsystem.repository;

import com.site.librarymanagementsystem.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
}
