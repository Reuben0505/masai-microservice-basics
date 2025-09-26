package com.example.student_service.service;

import com.example.student_service.dto.StudentDTO;
import com.example.student_service.exceptions.ResourceNotFoundException;
import com.example.student_service.model.Student;
import com.example.student_service.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    private StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo){
        this.repo = repo;
    }

    private StudentDTO toDTO(Student s){
        StudentDTO d = new StudentDTO();
        d.setId(s.getId());
        d.setName(s.getName());
        d.setAge(s.getAge());
        d.setCourse(s.getCourse());
        return d;
    }

    private Student toEntity(StudentDTO d){
        Student s = new Student();
        s.setName(d.getName());
        s.setAge(d.getAge());
        s.setCourse(d.getCourse());

        return s;
    }

    @Override
    public StudentDTO createStudent(StudentDTO dto) {

        Student s = repo.save(toEntity(dto));
        return toDTO(s);
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public StudentDTO getStudentById(Long id) {

        Student s = repo.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Student not found"));
        return toDTO(s);
    }
}
