package com.example.student_service.service;

import com.example.student_service.dto.StudentDTO;
import com.example.student_service.model.Student;

import java.util.List;

public interface StudentService {
    StudentDTO createStudent(StudentDTO dto);
    List<StudentDTO> getAllStudents();
    StudentDTO getStudentById(Long id);
}
