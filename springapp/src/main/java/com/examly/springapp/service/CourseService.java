package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Course;

public interface CourseService {
    Course save(Course c);
    List<Course> getAll();
    Course getById(Long id);
    Course update(Long id, Course c);
    List<Course> byInstructor(Long id);
    List<Course> byLevel(String level);
}
