package com.autentia.courses.service;

import com.autentia.courses.domain.Teacher;
import com.autentia.courses.repository.TeachersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeachersService {
    private final TeachersRepository repository;

    @Autowired
    public TeachersService(TeachersRepository repository) {
        this.repository = repository;
    }

    public List<Teacher> getTeachers() {
        return repository.getTeachers();
    }

    public void addNewTeacher(Teacher newTeacher) {
        repository.addTeacher(newTeacher);
    }
}
