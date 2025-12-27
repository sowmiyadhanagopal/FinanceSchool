package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.Student;

public interface StudentService {
    Student save(Student s);
    List<Student> getAll();
    Student getById(Long id);
    Student update(Long id, Student s);
    Student byEmail(String email);
}
