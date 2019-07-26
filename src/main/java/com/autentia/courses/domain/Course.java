package com.autentia.courses.domain;

import java.util.Objects;

public class Course {

    private int idCourse;
    private String title;
    private String level;
    private int numberOfHours;
    private boolean active;
    private int idTeacher;
    private String teacherName;

    public Course(){}

    public Course(int idCourse, String title, String level, int numberOfHours, boolean active, int idTeacher, String teacherName) {
        this.idCourse = idCourse;
        this.title = title;
        this.level = level;
        this.numberOfHours = numberOfHours;
        this.active = active;
        this.idTeacher = idTeacher;
        this.teacherName = teacherName;
    }

    public Course(String title, String level, int numberOfHours, boolean active, int idTeacher, String teacherName) {
        this.title = title;
        this.level = level;
        this.numberOfHours = numberOfHours;
        this.active = active;
        this.idTeacher = idTeacher;
        this.teacherName = teacherName;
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

    public String getTeacherName() {
        return teacherName;
    }

    public int getIdTeacher() {
        return idTeacher;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return idCourse == course.idCourse && numberOfHours == course.numberOfHours &&
                active == course.active &&
                title.equals(course.title) &&
                level.equals(course.level) &&
                idTeacher == course.idTeacher &&
                teacherName == teacherName;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, level, numberOfHours, active, idTeacher, teacherName);
    }

}
