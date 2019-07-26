package com.autentia.courses.repository;

import com.autentia.courses.domain.Course;
import com.autentia.courses.mapper.CoursesMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.LinkedList;
import java.util.List;

@Repository
public class CoursesRepository {

    private final CoursesMapper mapper;

    @Autowired
    public CoursesRepository(CoursesMapper mapper) {
        this.mapper = mapper;
    }

    public List<Course> getAllCourses() {
        final List<Course> allCourses = mapper.getCourses();

        return allCourses;
    }

    public List<String> getLevels() {
        final List<String> levels = mapper.getLevels();

        return levels;
    }

    public List<Course> getActiveCourses() {
        final List<Course> allCourses = mapper.getCourses();

        final List<Course> activeCourses =  new LinkedList<Course>();

        for (Course course : allCourses) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }
        return activeCourses;
    }

    public Course getCourse(int idCourse) {
        return mapper.getCourse(idCourse);
    }

    public void addCourse(Course newCourse) {

        mapper.addCourse(newCourse);
    }

    public void deleteCourse(int idCourse) {
        mapper.deleteCourse(idCourse);
    }

}
