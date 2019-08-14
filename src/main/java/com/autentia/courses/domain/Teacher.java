package com.autentia.courses.domain;

public class Teacher {

    private int idTeacher;
    private String teacherName;
    private String teacherPhoto;

    public Teacher(){}

    public Teacher(int idTeacher, String teacherName, String teacherPhoto) {
        this.idTeacher = idTeacher;
        this.teacherName = teacherName;
        this.teacherPhoto = teacherPhoto;
    }

    public int getIdTeacher() {
        return idTeacher;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public String getTeacherPhoto() {
        return teacherPhoto;
    }
}
