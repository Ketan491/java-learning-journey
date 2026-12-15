package com.academy.model;

public class Student {
    private final int studentId;
    private final String fullName;
    private final String email;
    private final int age;
    private final String course;

    public Student(int studentId, String fullName, String email, int age, String course) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.age = age;
        this.course = course;
    }
    public int getStudentId() { return studentId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public int getAge() { return age; }
    public String getCourse() { return course; }
}
