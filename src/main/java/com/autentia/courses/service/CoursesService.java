package com.autentia.courses.service;

import com.autentia.courses.domain.Course;
import com.autentia.courses.repository.CoursesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CoursesService {

    private final CoursesRepository repository;

    @Autowired
    public CoursesService(CoursesRepository repository) {
        this.repository = repository;
    }

    public List<String> getLevels() {
        return repository.getLevels();
    }

    public List<Course> getActiveCourses() {
        return repository.getActiveCourses();
    }

    public Course getCourse(int idCourse) {
        return repository.getCourse(idCourse);
    }

    public void addNewCourse(Course newCourse) {
        repository.addCourse(newCourse);
    }

    public void deleteOneCourse(int idCourse) {
        repository.deleteCourse(idCourse);
    }

}
