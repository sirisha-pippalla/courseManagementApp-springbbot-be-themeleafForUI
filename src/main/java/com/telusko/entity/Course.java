package com.telusko.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String courseName;
    private String trainerName;
    private Integer duration;
    private Double fees;


    //setters and getters

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Double getFees() {
        return fees;
    }

    public void setFees(Double fees) {
        this.fees = fees;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTrainerName() {
        return trainerName;
    }

    public void setTrainerName(String trainerName) {
        this.trainerName = trainerName;
    }

    //constructors
    public Course() {
        super();
    }

    public Course(String courseName, Integer duration, Double fees, Integer id, String trainerName) {
        super();
        this.courseName = courseName;
        this.duration = duration;
        this.fees = fees;
        this.id = id;
        this.trainerName = trainerName;
    }

    //tostring method for debugging

    @Override
    public String toString() {
        return "Course{" +
                "courseName='" + courseName + '\'' +
                ", id=" + id +
                ", trainerName='" + trainerName + '\'' +
                ", duration=" + duration +
                ", fees=" + fees +
                '}';
    }
}
