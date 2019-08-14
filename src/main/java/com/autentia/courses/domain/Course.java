package com.autentia.courses.domain;

import java.util.Objects;

public class Course {

    private int idCourse;
    private String title;
    private String level;
    private int numberOfHours;
    private boolean active;
    private Teacher teacher;
    private String coursePhoto;

    public Course(){}

    public Course(int idCourse, String title, String level, int numberOfHours, boolean active, String coursePhoto, Teacher teacher) {
        this.idCourse = idCourse;
        this.title = title;
        this.level = level;
        this.numberOfHours = numberOfHours;
        this.active = active;
        this.coursePhoto = coursePhoto;
        this.teacher = teacher;
    }

    public Course(String title, String level, int numberOfHours, boolean active, String coursePhoto, Teacher teacher) {
        this.title = title;
        this.level = level;
        this.numberOfHours = numberOfHours;
        this.active = active;
        this.teacher = teacher;
        this.coursePhoto = coursePhoto;
    }

    public int getIdCourse() {
        return idCourse;
    }

    public String getTitle() {
        return title;
    }

    public String getLevel() {
        return level;
    }

    public int getNumberOfHours() {
        return numberOfHours;
    }

    public boolean isActive() {
        return active;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public String getCoursePhoto() {
        return coursePhoto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return idCourse == course.idCourse && numberOfHours == course.numberOfHours &&
                active == course.active &&
                title.equals(course.title) &&
                coursePhoto.equals(course.coursePhoto) &&
                level.equals(course.level) &&
                teacher.equals(course.teacher);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, level, numberOfHours, active, teacher, coursePhoto);
    }

}
