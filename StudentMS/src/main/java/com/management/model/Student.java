package com.management.model;

import org.bson.types.ObjectId;

public class Student {
    private ObjectId id;
    private String rollNo;
    private String name;
    private String email;
    private String course;

    public Student() {}
    public Student(String rollNo, String name, String email, String course) {
        this.rollNo = rollNo; this.name = name; this.email = email; this.course = course;
    }
    public ObjectId getId() { return id; }
    public void setId(ObjectId id) { this.id = id; }
    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}