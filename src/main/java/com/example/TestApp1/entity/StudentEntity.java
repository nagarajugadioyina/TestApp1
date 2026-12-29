package com.example.TestApp1.entity;


public class StudentEntity {
	Integer id;
    String name;
    String course;
    Double fee;

    public StudentEntity() {
    }

    public StudentEntity(Integer id, String name, String course, Double fee) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.fee = fee;
    }
    
    public Integer getId() {
    	return id;
    }
    public String getName() {
    	return name;
    }
    public String getCourse() {
    	return course;
    }
    public Double getFee() {
    	return fee;
    }
    

}
