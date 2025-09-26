package com.example.enrollment_service.service;

import com.example.enrollment_service.dto.CourseDTO;
import com.example.enrollment_service.dto.EnrollmentResponseDTO;
import com.example.enrollment_service.dto.StudentDTO;
import com.example.enrollment_service.exceptions.BadRequestException;
import com.example.enrollment_service.exceptions.ResourceNotFoundException;
import com.example.enrollment_service.model.Enrollment;
import com.example.enrollment_service.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class EnrollmentServiceImpl implements EnrollmentService{

    @Autowired
    private EnrollmentRepository repo;

    private RestTemplate restTemplate;

    private final String studentServiceUrl = "http://localhost:8001/students/{id}";
    private final String courseServiceUrl = "http://localhost:8002/courses/{id}";

    public EnrollmentServiceImpl(EnrollmentRepository repo,RestTemplate restTemplate){
        this.repo=repo;
        this.restTemplate=restTemplate;
    }

    @Override
    public Long enrollStudentInCourse(Long studentId, Long courseId) {
        if (studentId == null || studentId <= 0 || courseId == null || courseId <= 0) {
            throw new BadRequestException("Invalid studentId or courseId");
        }
        StudentDTO student;
        try {
            student = restTemplate.getForObject(studentServiceUrl, StudentDTO.class, studentId);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException("Student not found");
        } catch (Exception ex) {
            throw new RuntimeException("Error calling Student service: " + ex.getMessage());
        }

        // ensure course exists
        try {
            restTemplate.getForObject(courseServiceUrl, CourseDTO.class, courseId);
        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResourceNotFoundException("Course not found");
        } catch (Exception ex) {
            throw new RuntimeException("Error calling Course service: " + ex.getMessage());
        }

        // avoid duplicate enrollment
        if (repo.existsByStudentIdAndCourseId(studentId, courseId)) {
            throw new BadRequestException("Student already enrolled in this course");
        }

        Enrollment e = new Enrollment(studentId, courseId);
        Enrollment saved = repo.save(e);
        return saved.getId();
    }


@Override
public EnrollmentResponseDTO getEnrollmentsForStudent(Long studentId) {
    if (studentId == null || studentId <= 0) {
        throw new BadRequestException("Invalid studentId");
    }

    StudentDTO student;
    try {
        student = restTemplate.getForObject(studentServiceUrl, StudentDTO.class, studentId);
    } catch (HttpClientErrorException.NotFound ex) {
        throw new ResourceNotFoundException("Student not found");
    } catch (Exception ex) {
        throw new RuntimeException("Error calling Student service: " + ex.getMessage());
    }

    List<Enrollment> enrollments = repo.findByStudentId(studentId);
    List<String> courseNames = new ArrayList<>();
    for (Enrollment en : enrollments) {
        try {
            CourseDTO c = restTemplate.getForObject(courseServiceUrl, CourseDTO.class, en.getCourseId());
            if (c != null && c.getCourse() != null) {
                courseNames.add(c.getCourse());
            }
        } catch (HttpClientErrorException.NotFound ex) {
            // If course was removed, skip it
        } catch (Exception ex) {
            // If other error, skip and continue
        }
    }

    return new EnrollmentResponseDTO(student.getName(), courseNames);
}
}
