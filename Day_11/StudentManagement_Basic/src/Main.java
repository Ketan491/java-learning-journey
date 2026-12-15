
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

import dao.StudentDAO;
import model.Student;
import util.DBConnection;

public class Main {
  private static final Scanner input = new Scanner(System.in);
  private static final StudentDAO studentDAO = new StudentDAO();

  public static void main(String[] args) {
    System.out.println("Academy Student Management System");
    checkDatabaseConnection();

    boolean running = true;
    while (running) {
      showMenu();
      String choice = readRequired("Choose an option: ");

      try {
        if (choice.equals("1")) {
          addStudent();
        } else if (choice.equals("2")) {
          listStudents();
        } else if (choice.equals("3")) {
          searchStudent();
        } else if (choice.equals("4")) {
          updateStudent();
        } else if (choice.equals("5")) {
          deleteStudent();
        } else if (choice.equals("6")) {
          running = false;
        } else {
          System.out.println("Please choose a number from 1 to 6.");
        }
      } catch (SQLException e) {
        showDatabaseError(e);
      }
    }

    System.out.println("Goodbye.");
  }

  private static void checkDatabaseConnection() {
    try (Connection connection = DBConnection.getConnection()) {
      if (connection.isValid(2)) {
        System.out.println("Connected to the database.");
      }
    } catch (SQLException e) {
      System.out.println("Could not connect to MySQL: " + e.getMessage());
      System.out.println("Check MySQL and the database settings, then try again.");
    }
  }

  private static void showMenu() {
    System.out.println("\n--- MENU ---");
    System.out.println("1. Add student");
    System.out.println("2. List students");
    System.out.println("3. Search student by ID");
    System.out.println("4. Update student");
    System.out.println("5. Delete student");
    System.out.println("6. Exit");
  }

  private static void addStudent() throws SQLException {
    Student student = readStudentDetails();
    int newId = studentDAO.addStudent(student);
    System.out.println("Student added. New student ID: " + newId);
  }

  private static void listStudents() throws SQLException {
    List<Student> students = studentDAO.getAllStudents();
    if (students.isEmpty()) {
      System.out.println("There are no students to display.");
    } else {
      printStudents(students);
    }
  }

  private static void searchStudent() throws SQLException {
    int id = readPositiveNumber("Enter student ID: ");
    Student student = studentDAO.findById(id);

    if (student == null) {
      System.out.println("Student ID " + id + " was not found.");
    } else {
      printStudents(java.util.Collections.singletonList(student));
    }
  }

  private static void updateStudent() throws SQLException {
    int id = readPositiveNumber("Enter the ID of the student to update: ");
    Student oldStudent = studentDAO.findById(id);

    if (oldStudent == null) {
      System.out.println("Student ID " + id + " was not found. Nothing was updated.");
      return;
    }

    System.out.println("Enter the new student details:");
    Student newStudent = readStudentDetails();
    newStudent.setStudentId(id);

    if (studentDAO.updateStudent(newStudent)) {
      System.out.println("Student updated successfully.");
    } else {
      System.out.println("Student ID " + id + " was not found. Nothing was updated.");
    }
  }

  private static void deleteStudent() throws SQLException {
    int id = readPositiveNumber("Enter the ID of the student to delete: ");

    if (studentDAO.deleteStudent(id)) {
      System.out.println("Student deleted successfully.");
    } else {
      System.out.println("Student ID " + id + " was not found. Nothing was deleted.");
    }
  }

  private static Student readStudentDetails() {
    String name = readRequired("Full name: ");
    String email = readEmail();
    String phone = readRequired("Phone: ");
    int age = readNumberInRange("Age (1 to 120): ", 1, 120);
    int courseId = readPositiveNumber("Course ID: ");
    return new Student(0, name, email, phone, age, courseId);
  }

  private static String readEmail() {
    while (true) {
      String email = readRequired("Email: ");
      if (email.contains("@") && email.indexOf('@') > 0
          && email.lastIndexOf('.') > email.indexOf('@') + 1
          && email.lastIndexOf('.') < email.length() - 1) {
        return email;
      }
      System.out.println("Please enter a valid email address.");
    }
  }

  private static String readRequired(String prompt) {
    while (true) {
      System.out.print(prompt);
      String value = input.nextLine().trim();
      if (!value.isEmpty()) {
        return value;
      }
      System.out.println("This field cannot be blank.");
    }
  }

  private static int readPositiveNumber(String prompt) {
    return readNumberInRange(prompt, 1, Integer.MAX_VALUE);
  }

  private static int readNumberInRange(String prompt, int minimum, int maximum) {
    while (true) {
      String value = readRequired(prompt);
      try {
        int number = Integer.parseInt(value);
        if (number >= minimum && number <= maximum) {
          return number;
        }
      } catch (NumberFormatException e) {
        // Print the same helpful message for letters and out-of-range numbers.
      }
      System.out.println("Enter a whole number from " + minimum + " to " + maximum + ".");
    }
  }

  private static void printStudents(List<Student> students) {
    System.out.printf("%n%-6s | %-24s | %-30s | %-16s | %-3s | %-8s%n",
        "ID", "Full name", "Email", "Phone", "Age", "Course ID");
    System.out.println(
        "-----------------------------------------------------------------------------------------------------");

    for (Student student : students) {
      String phone = student.getPhone();
      if (phone == null) {
        phone = "";
      }
      System.out.printf("%-6d | %-24s | %-30s | %-16s | %-3d | %-8d%n",
          student.getStudentId(), student.getFullName(), student.getEmail(),
          phone, student.getAge(), student.getCourseId());
    }
  }

  private static void showDatabaseError(SQLException e) {
    if (e.getErrorCode() == 1062) {
      System.out.println("That email address is already in use. Please use another email.");
    } else if (e.getErrorCode() == 1452) {
      System.out.println("That course ID does not exist. Check the courses table.");
    } else {
      System.out.println("A database error occurred: " + e.getMessage());
    }
    System.out.println("The program is still running. You can choose another menu option.");
  }
}


