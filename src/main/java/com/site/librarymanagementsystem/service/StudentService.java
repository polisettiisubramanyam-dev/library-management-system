package com.site.librarymanagementsystem.service;

import com.site.librarymanagementsystem.dto.CreateStudentRequest;
import com.site.librarymanagementsystem.dto.StudentResponse;
import com.site.librarymanagementsystem.dto.UpdateStudentRequest;
import com.site.librarymanagementsystem.entity.StudentEntity;
import com.site.librarymanagementsystem.exception.StudentNotFoundException;
import com.site.librarymanagementsystem.mapper.StudentDtoToEntity;
import com.site.librarymanagementsystem.mapper.StudentEntityToDto;
import com.site.librarymanagementsystem.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepository repository;

    @Autowired
    StudentEntityToDto entityToDto;

    @Autowired
    StudentDtoToEntity dtoToEntity;

    public StudentResponse createStudent(
            CreateStudentRequest request) {
        StudentEntity entity = dtoToEntity.requestToEntity(request);
        repository.save(entity);
        StudentResponse response = entityToDto.entityToDto(entity);
        return response;
    }

    public StudentResponse getStudentById(Long id) {
        Optional<StudentEntity> entity = repository.findById(id);
        if(entity.isPresent()) {
            StudentEntity student = entity.get();
            StudentResponse response = entityToDto.entityToDto(student);
            return response;
        } else {
            throw new StudentNotFoundException("The student was not exist with give id...");
        }
    }

    public List<StudentResponse> getAllStudent() {
        List<StudentEntity> student = repository.findAll();
        List<StudentResponse> studentsList = entityToDto.entityToDtoList(student);
        return studentsList;
    }

    public String deleteStudentById(Long id) {
        Optional<StudentEntity> student = repository.findById(id);
        if(student.isPresent()) {
            repository.deleteById(id);
            return "The student details was removed from the DB...";
        } else {
            throw new StudentNotFoundException("The student was not present with given id..");
        }
    }

    public StudentResponse updateStudentById(
            Long id, UpdateStudentRequest request) {
        Optional<StudentEntity> optional = repository.findById(id);
        if(optional.isPresent()) {
            StudentEntity student = optional.get();
            student.setCollege(request.getCollege());
            student.setBranch(request.getBranch());
            student.setYear(request.getYear());
            student.setPhoneNumber(request.getPhoneNumber());
            repository.save(student);
            return entityToDto.entityToDto(student);
        }
        else {
            throw new StudentNotFoundException("Student not found");
        }
    }
}
