package com.example.Course.Registration.controller;


import com.example.Course.Registration.model.Course;
import com.example.Course.Registration.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {

    @Autowired
    CourseService courseService;

    @GetMapping("/courses")
    public List<Course> getAllCourses(){
        return courseService.getAllCourses();
    }


    @PostMapping("/add/course")
    public String addCourse(Course course){
        return courseService.addCourse(course);
    }

}
