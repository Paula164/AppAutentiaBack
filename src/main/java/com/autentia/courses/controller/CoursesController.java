package com.autentia.courses.controller;

import com.autentia.courses.domain.Course;
import com.autentia.courses.service.CoursesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class CoursesController {


    private CoursesService coursesService;

    @Autowired
    public CoursesController(CoursesService coursesService) {
        this.coursesService = coursesService;
    }

    @RequestMapping(value = "/levels", method = RequestMethod.GET)
    public List<String> getLevels() {
        return coursesService.getLevels();
    }

    @RequestMapping(value = "/courses", method = RequestMethod.GET)
    public List<Course> getActiveCourses() {
        return coursesService.getActiveCourses();
    }

    @RequestMapping(value = "/courses/{idCourse}", method = RequestMethod.GET)
    public Course getCourse(@PathVariable("idCourse") int idCourse) {
        return coursesService.getCourse(idCourse);
    }

    @RequestMapping(value = "/courses", method = RequestMethod.POST)
    public ResponseEntity addNewCourse(@RequestBody Course newCourse) {
        if(newCourse.getTitle() == null || newCourse.getLevel() == null || newCourse.getNumberOfHours() < 1) {
            return new ResponseEntity<Void>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        coursesService.addNewCourse(newCourse);
        return new ResponseEntity<Void>(HttpStatus.OK);
    }

    @RequestMapping(value = "/courses/{idCourse}", method = RequestMethod.DELETE)
    public ResponseEntity deleteOneCourse(@PathVariable("idCourse") int idCourse) {
        if(idCourse < 1) {
            return new ResponseEntity<Void>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        coursesService.deleteOneCourse(idCourse);
        return new ResponseEntity<Void>(HttpStatus.OK);
    }

}
