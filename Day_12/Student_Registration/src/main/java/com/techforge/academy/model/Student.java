package com.techforge.academy.model;

public class Student {
    private int studentId;
    private String fullName;
    private String email;
    private int age;
    private String course;

    public Student() {
    }

    public Student(int studentId, String fullName, String email, int age, String course) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.age = age;
        this.course = course;
    }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
}
