package com.site.librarymanagementsystem.controller;

import com.site.librarymanagementsystem.dto.CreateStudentRequest;
import com.site.librarymanagementsystem.dto.StudentResponse;
import com.site.librarymanagementsystem.dto.UpdateStudentRequest;
import com.site.librarymanagementsystem.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    StudentService service;

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(
            @Valid @RequestBody CreateStudentRequest request) {
        StudentResponse response = service.createStudent(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudentById(
            @PathVariable Long id) {
        StudentResponse response = service.getStudentById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {
        List<StudentResponse> students = service.getAllStudent();
        return ResponseEntity.ok(students);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudentById(
            @PathVariable Long id) {
        String status = service.deleteStudentById(id);
        return ResponseEntity.ok(status);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudentById(
            @PathVariable Long id, @Valid @RequestBody UpdateStudentRequest request) {
        StudentResponse response = service.updateStudentById(id, request);
        return ResponseEntity.ok(response);
    }
}


