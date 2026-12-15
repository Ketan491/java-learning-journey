package com.academy.dao;

import com.academy.model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static final String URL = setting("ACADEMY_DB_URL", "jdbc:mysql://127.0.0.1:3306/academy_db?serverTimezone=UTC");
    private static final String USER = setting("ACADEMY_DB_USER", null);
    private static final String PASSWORD = setting("ACADEMY_DB_PASSWORD", null);

    private static String setting(String key, String fallback) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? fallback : value;
    }

    private Connection connect() throws SQLException {
        if (USER == null || PASSWORD == null) {
            throw new SQLException("Database credentials are not configured. Set ACADEMY_DB_USER and ACADEMY_DB_PASSWORD.");
        }
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            throw new SQLException("MySQL Connector/J is not available to the application.", ex);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void addStudent(String fullName, String email, int age, String course) throws SQLException {
        String sql = "INSERT INTO students (full_name, email, age, course) VALUES (?, ?, ?, ?)";
        try (Connection connection = connect(); PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fullName);
            statement.setString(2, email);
            statement.setInt(3, age);
            statement.setString(4, course);
            statement.executeUpdate();
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT student_id, full_name, email, age, course FROM students ORDER BY student_id DESC";
        try (Connection connection = connect(); PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                students.add(new Student(results.getInt("student_id"), results.getString("full_name"),
                    results.getString("email"), results.getInt("age"), results.getString("course")));
            }
        }
        return students;
    }
}
