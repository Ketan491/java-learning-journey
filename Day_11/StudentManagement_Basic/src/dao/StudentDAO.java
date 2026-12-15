package dao;

import model.Student;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static final String STUDENT_COLUMNS =
            "student_id, full_name, email, phone, age, course_id";

    public int addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO students (full_name, email, phone, age, course_id) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            setStudentDetails(statement, student);
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    int newId = keys.getInt(1);
                    student.setStudentId(newId);
                    return newId;
                }
            }
        }

        throw new SQLException("Could not get the new student ID.");
    }

    public List<Student> getAllStudents() throws SQLException {
        String sql = "SELECT " + STUDENT_COLUMNS + " FROM students ORDER BY student_id";
        List<Student> students = new ArrayList<Student>();

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                students.add(readStudent(results));
            }
        }
        return students;
    }

    public Student findById(int studentId) throws SQLException {
        String sql = "SELECT " + STUDENT_COLUMNS + " FROM students WHERE student_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);

            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    return readStudent(results);
                }
            }
        }
        return null;
    }

    public boolean updateStudent(Student student) throws SQLException {
        String sql = "UPDATE students SET full_name = ?, email = ?, phone = ?, age = ?, course_id = ? WHERE student_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            setStudentDetails(statement, student);
            statement.setInt(6, student.getStudentId());
            return statement.executeUpdate() > 0;
        }
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            return statement.executeUpdate() > 0;
        }
    }

    private void setStudentDetails(PreparedStatement statement, Student student) throws SQLException {
        statement.setString(1, student.getFullName());
        statement.setString(2, student.getEmail());
        statement.setString(3, student.getPhone());
        statement.setInt(4, student.getAge());
        statement.setInt(5, student.getCourseId());
    }

    private Student readStudent(ResultSet results) throws SQLException {
        return new Student(
                results.getInt("student_id"),
                results.getString("full_name"),
                results.getString("email"),
                results.getString("phone"),
                results.getInt("age"),
                results.getInt("course_id"));
    }
}

