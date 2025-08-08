package com.example.Course.Registration.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
public class Course {

    @Id
    private String courseId;
    private String courseName;
    private String trainer;
    private int courseDuration;


    public Course(String courseId, String courseName, String trainer, int courseDuration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.trainer = trainer;
        this.courseDuration = courseDuration;
    }
}
