package model;

public class Student {
    private int studentId;
    private String fullName;
    private String email;
    private String phone;
    private int age;
    private int courseId;

    public Student(int studentId, String fullName, String email, String phone, int age, int courseId) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.age = age;
        this.courseId = courseId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public int getAge() {
        return age;
    }

    public int getCourseId() {
        return courseId;
    }
}

