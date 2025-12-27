package com.examly.springapp.service;

import java.util.*;
import org.springframework.data.domain.Page;
import com.examly.springapp.model.*;

public interface InstructorService {
    Instructor save(Instructor i);
    List<Instructor> getAll();
    Instructor getById(Long id);
    Instructor update(Long id, Instructor i);
    Page<Instructor> getPaged(int page,int size);
    List<Instructor> getBySpecialization(String s);
}
