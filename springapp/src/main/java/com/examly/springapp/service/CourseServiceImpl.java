package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Course;
import com.examly.springapp.repository.CourseRepo;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepo repo;

    @Override
    public Course save(Course c) {
        return repo.save(c);
    }

    @Override
    public List<Course> getAll() {
        return repo.findAll();
    }

    @Override
    public Course getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Course update(Long id, Course c) {
        c.setCourseId(id);
        return repo.save(c);
    }

    @Override
    public List<Course> byInstructor(Long id) {
        return repo.findByInstructorInstructorId(id);
    }

    @Override
    public List<Course> byLevel(String level) {
        return repo.findByLevel(level);
    }
}
