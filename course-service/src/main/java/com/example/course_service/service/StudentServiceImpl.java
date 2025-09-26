package com.example.course_service.service;

import com.example.course_service.dto.CourseDTO;
import com.example.course_service.exceptions.ResourceNotFoundException;
import com.example.course_service.model.Course;
import com.example.course_service.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo){
        this.repo=repo;
    }

    private CourseDTO toDTO(Course c){
        CourseDTO cd = new CourseDTO();
        cd.setId(c.getId());
        cd.setCourse(c.getCourse());
        cd.setDuration(c.getDuration());

        return cd;
    }

    private Course toEntity(CourseDTO cd){
        Course c = new Course();
        c.setId(cd.getId());
        c.setCourse(cd.getCourse());
        c.setDuration(cd.getDuration());

        return c;
    }



    @Override
    public CourseDTO createCourse(CourseDTO dto) {
        Course saved = repo.save(toEntity(dto));
        return toDTO(saved);
    }

    @Override
    public List<CourseDTO> getAllCourses() {
        return repo.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @Override
    public CourseDTO getCourseById(Long id) {
        Course c = repo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Course doesn't exist"));
        return toDTO(c);
    }
}
