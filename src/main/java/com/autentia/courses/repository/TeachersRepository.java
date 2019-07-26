package com.autentia.courses.repository;

import com.autentia.courses.domain.Teacher;
import com.autentia.courses.mapper.TeachersMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TeachersRepository {

    private final TeachersMapper mapper;

    @Autowired
    public TeachersRepository(TeachersMapper mapper) {
        this.mapper = mapper;
    }

    public List<Teacher> getTeachers() {
        final List<Teacher> teachers = mapper.getTeachers();

        return teachers;
    }

    public void addTeacher(Teacher newTeacher) {
        mapper.addTeacher(newTeacher);
    }
}
