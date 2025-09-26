package com.example.enrollment_service.service;

import com.example.enrollment_service.dto.EnrollmentResponseDTO;

public interface EnrollmentService {
    Long enrollStudentInCourse(Long studentId, Long courseId);
    EnrollmentResponseDTO getEnrollmentsForStudent(Long studentId);
}

