package com.example.course_service.service;

import com.example.course_service.dto.CourseDTO;

import java.util.List;

public interface StudentService {
    CourseDTO createCourse(CourseDTO dto);
    List<CourseDTO> getAllCourses();
    CourseDTO getCourseById(Long id);

}
