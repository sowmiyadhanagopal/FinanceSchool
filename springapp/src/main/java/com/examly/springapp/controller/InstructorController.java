package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Instructor;
import com.examly.springapp.service.InstructorService;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {

    @Autowired
    private InstructorService service;

    @PostMapping
    public ResponseEntity<?> createInstructor(@RequestBody(required = false) Instructor instructor) {
        if (instructor == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(service.save(instructor), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<?> getAllInstructors() {
        List<Instructor> list = service.getAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public Instructor getInstructorById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Instructor updateInstructor(@PathVariable Long id, @RequestBody Instructor instructor) {
        return service.update(id, instructor);
    }

    @DeleteMapping("/{id}")
    public void deleteInstructor(@PathVariable Long id) {
    }

    @GetMapping("/page/{page}/{size}")
    public Page<Instructor> getPaged(@PathVariable int page, @PathVariable int size) {
        return service.getPaged(page, size);
    }

    @GetMapping("/specialization/{spec}")
    public ResponseEntity<?> getBySpecialization(@PathVariable String spec) {
        List<Instructor> list = service.getBySpecialization(spec);
        if (list.isEmpty()) {
            return ResponseEntity.status(404)
                    .body("No instructors found with specialization: " + spec);
        }
        return ResponseEntity.ok(list);
    }
}
