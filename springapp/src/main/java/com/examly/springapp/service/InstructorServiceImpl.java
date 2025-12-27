package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.repository.InstructorRepo;

@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired
    private InstructorRepo repo;

    @Override
    public Instructor save(Instructor i) {
        return repo.save(i);
    }

    @Override
    public List<Instructor> getAll() {
        return repo.findAll();
    }

    @Override
    public Instructor getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Instructor update(Long id, Instructor i) {
        i.setInstructorId(id);
        return repo.save(i);
    }

    @Override
    public Page<Instructor> getPaged(int page, int size) {
        return repo.findAll(PageRequest.of(page, size, Sort.by("instructorId")));
    }

    @Override
    public List<Instructor> getBySpecialization(String specialization) {
        return repo.findBySpecialization(specialization);
    }
}
