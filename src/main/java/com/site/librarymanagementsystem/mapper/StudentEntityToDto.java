package com.site.librarymanagementsystem.mapper;

import com.site.librarymanagementsystem.dto.StudentResponse;
import com.site.librarymanagementsystem.entity.StudentEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StudentEntityToDto {
    public StudentResponse entityToDto(
            StudentEntity entity) {
        StudentResponse student = new StudentResponse();
        student.setCollege(entity.getCollege());
        student.setBranch(entity.getBranch());
        student.setYear(entity.getYear());
        student.setPhoneNumber(entity.getPhoneNumber());
        return student;
    }

    public List<StudentResponse> entityToDtoList(
            List<StudentEntity> students) {
        List<StudentResponse> listOfStudents = new ArrayList<>();
        for(StudentEntity student : students) {
            listOfStudents.add(entityToDto(student));
        }
        return listOfStudents;
    }
}
