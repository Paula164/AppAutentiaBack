package com.autentia.courses.controller;

import com.autentia.courses.domain.Course;
import com.autentia.courses.domain.Teacher;
import com.autentia.courses.service.TeachersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TeachersController {

    private TeachersService teachersService;

    @Autowired
    public TeachersController(TeachersService teachersService) {
        this.teachersService = teachersService;
    }

    @RequestMapping(value = "/teachers", method = RequestMethod.GET)
    public List<Teacher> getTeachers() {
        return teachersService.getTeachers();
    }

    @RequestMapping(value = "/teachers", method = RequestMethod.POST)
    public void addNewTeacher(@RequestBody Teacher newTeacher) {
        teachersService.addNewTeacher(newTeacher);
    }


}
