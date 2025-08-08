package com.example.Course.Registration.service;


import com.example.Course.Registration.model.CourseRegistry;
import com.example.Course.Registration.repository.CourseRegistryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseRegistryService {

    @Autowired
    CourseRegistryRepo courseRegistryRepo;

    public List<CourseRegistry> getEnrolledStudents() {
        return courseRegistryRepo.findAll();
    }

    public String enrollCourse(CourseRegistry courseRegistry) {
        courseRegistryRepo.save(courseRegistry);
        return "Enrolled";
    }
}
