package com.example.student_service.controller;

import com.example.student_service.dto.StudentDTO;
import com.example.student_service.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    public StudentController(StudentService service){
        this.service=service;
    }

    @PostMapping("/add")
    public ResponseEntity<StudentDTO> addStudent(@Valid @RequestBody StudentDTO dto){
    StudentDTO saved = service.createStudent(dto);
    URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
            .buildAndExpand(saved.getId()).toUri();

    return new ResponseEntity<>(saved , HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDTO> getStudentById(@PathVariable Long id){
        StudentDTO student = service.getStudentById(id);
        return new ResponseEntity<>(student , HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents(){
        return new ResponseEntity<>(service.getAllStudents(),HttpStatus.OK);
    }
}
