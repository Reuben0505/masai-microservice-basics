package com.example.enrollment_service.controller;

import com.example.enrollment_service.dto.EnrollmentResponseDTO;
import com.example.enrollment_service.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/enroll")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping("/{studentId}/{courseId}")
    public ResponseEntity<?> enroll(@PathVariable Long studentId, @PathVariable Long courseId) {
        Long id = service.enrollStudentInCourse(studentId, courseId);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "enrolled", "enrollmentId", id));
    }

    @GetMapping("/enrollments/{studentId}")
    public ResponseEntity<EnrollmentResponseDTO> getEnrollments(@PathVariable Long studentId) {
        return ResponseEntity.ok(service.getEnrollmentsForStudent(studentId));
    }
}
