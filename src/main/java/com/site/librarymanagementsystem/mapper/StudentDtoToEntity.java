package com.site.librarymanagementsystem.mapper;

import com.site.librarymanagementsystem.dto.CreateStudentRequest;
import com.site.librarymanagementsystem.dto.UpdateStudentRequest;
import com.site.librarymanagementsystem.entity.StudentEntity;
import org.springframework.stereotype.Component;

@Component
public class StudentDtoToEntity {
    public StudentEntity requestToEntity(
            CreateStudentRequest request) {
        StudentEntity student = new StudentEntity();
        student.setCollege(request.getCollege());
        student.setBranch(request.getBranch());
        student.setYear(request.getYear());
        student.setPhoneNumber(request.getPhoneNumber());
        return student;
    }

    public StudentEntity requestToEntity(
            UpdateStudentRequest request) {
        StudentEntity student = new StudentEntity();
        student.setCollege(request.getCollege());
        student.setBranch(request.getBranch());
        student.setYear(request.getYear());
        student.setPhoneNumber(request.getPhoneNumber());
        return student;
    }
}
