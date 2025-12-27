package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Student;
import com.examly.springapp.repository.StudentRepo;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepo repo;

    @Override
    public Student save(Student s) {
        return repo.save(s);
    }

    @Override
    public List<Student> getAll() {
        return repo.findAll();
    }

    @Override
    public Student getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Student update(Long id, Student s) {
        s.setStudentId(id);
        return repo.save(s);
    }

    @Override
    public Student byEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }
}
