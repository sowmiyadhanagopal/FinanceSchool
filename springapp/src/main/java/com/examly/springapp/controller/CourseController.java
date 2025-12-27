package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Course;
import com.examly.springapp.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    // Create a new course
    @PostMapping
    public ResponseEntity<Course> createCourse(@RequestBody Course course) {
        return new ResponseEntity<>(service.save(course), HttpStatus.CREATED);
    }

    // Get all courses
    @GetMapping
    public List<Course> getAllCourses() {
        return service.getAll();
    }

    // Get a course by ID
    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return service.getById(id);
    }

    // Update a course
    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {
        return service.update(id, course);
    }

    // Get courses by instructor ID
    @GetMapping("/instructor/{id}")
    public List<Course> getByInstructor(@PathVariable Long id) {
        return service.byInstructor(id);
    }

   @GetMapping("/level/{level}")
public ResponseEntity<String> getByLevel(@PathVariable String level) {
    List<Course> courses = service.byLevel(level);

    if (courses == null || courses.isEmpty()) {
        // Return 204 with specific message in body
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body("No courses found at level: " + level);
    }

    // If courses exist, return them as JSON
    return ResponseEntity.ok().body(courses.toString());
}


}
