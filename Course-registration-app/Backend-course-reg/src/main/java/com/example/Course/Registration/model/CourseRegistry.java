package com.example.Course.Registration.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;


@Entity
@Data
public class CourseRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String courseName;
    private String name;
    private String emailId;

    public CourseRegistry(int id, String courseName, String name, String emailId) {
        this.courseName = courseName;
        this.name = name;
        this.emailId = emailId;
    }

    public CourseRegistry() {
    }
}
