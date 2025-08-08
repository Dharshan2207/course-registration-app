package com.example.Course.Registration.controller;


import com.example.Course.Registration.model.CourseRegistry;
import com.example.Course.Registration.service.CourseRegistryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseRegistryController {
    @Autowired
    CourseRegistryService courseRegistryService;

    @GetMapping("/enrolled-students")
    public List<CourseRegistry> getEnrolledStudents(){
        return courseRegistryService.getEnrolledStudents();
    }

    @PostMapping("/enroll")
    public String enrollCourse(CourseRegistry courseRegistry){
        return courseRegistryService.enrollCourse(courseRegistry);
    }
}
