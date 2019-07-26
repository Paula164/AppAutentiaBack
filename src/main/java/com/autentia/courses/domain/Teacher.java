package com.autentia.courses.domain;

public class Teacher {

    private int idTeacher;
    private String teacherName;

    public Teacher(){}

    public Teacher(int idTeacher, String teacherName) {
        this.idTeacher = idTeacher;
        this.teacherName = teacherName;
    }

    public int getIdTeacher() {
        return idTeacher;
    }

    public String getTeacherName() {
        return teacherName;
    }
}
