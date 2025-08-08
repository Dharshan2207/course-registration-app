package com.example.Course.Registration.service;


import com.example.Course.Registration.model.Course;
import com.example.Course.Registration.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public String addCourse(Course course) {
        courseRepo.save(course);
        return "Added";
    }

}
