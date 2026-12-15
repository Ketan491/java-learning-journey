import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

// Student class
class Student {

  String id;
  String name;
  String email;
  String course;

  // Constructor
  Student(String id, String name, String email, String course) {
    this.id = id;
    this.name = name;
    this.email = email;
    this.course = course;
  }

  // Display student details
  void display() {
    System.out.println("Student ID: " + id);
    System.out.println("Name: " + name);
    System.out.println("Email: " + email);
    System.out.println("Course: " + course);
    System.out.println("----------------------");
  }
}

// Main class
public class StudentRecordFileManager {

  static Scanner sc = new Scanner(System.in);

  static String fileName = "students.txt";

  // Add student record
  public static void addRecord() {

    System.out.print("Enter Student ID: ");
    String id = sc.nextLine().trim();

    System.out.print("Enter Student Name: ");
    String name = sc.nextLine().trim();

    System.out.print("Enter Email: ");
    String email = sc.nextLine().trim();

    System.out.print("Enter Course: ");
    String course = sc.nextLine().trim();

    // Validate input
    if (id.isEmpty() || name.isEmpty() ||
        email.isEmpty() || course.isEmpty()) {

      System.out.println("All fields are required!");
      return;
    }

    // Check duplicate ID
    ArrayList<Student> students = readRecords();

    for (int i = 0; i < students.size(); i++) {

      if (students.get(i).id.equalsIgnoreCase(id)) {
        System.out.println("Student ID already exists!");
        return;
      }
    }

    // Append record to file
    try {

      FileWriter fw = new FileWriter(fileName, true);

      fw.write(id + "," + name + "," + email + "," + course + "\n");

      fw.close();

      System.out.println("Student record added successfully!");

    } catch (IOException e) {

      System.out.println("Error writing file: " + e.getMessage());
    }
  }

  // Read all records from file
  public static ArrayList<Student> readRecords() {

    ArrayList<Student> students = new ArrayList<>();

    File file = new File(fileName);

    if (!file.exists()) {
      return students;
    }

    try {

      BufferedReader br = new BufferedReader(
          new FileReader(fileName));

      String line;

      while ((line = br.readLine()) != null) {

        String data[] = line.split(",", -1);

        if (data.length == 4) {

          Student s = new Student(
              data[0], data[1], data[2], data[3]);

          students.add(s);
        }
      }

      br.close();

    } catch (IOException e) {

      System.out.println("Error reading file: " + e.getMessage());
    }

    return students;
  }

  // View all student records
  public static void viewRecords() {

    ArrayList<Student> students = readRecords();

    if (students.isEmpty()) {
      System.out.println("No student records found!");
      return;
    }

    System.out.println("\n===== ALL STUDENT RECORDS =====");

    for (int i = 0; i < students.size(); i++) {

      System.out.println("Serial Number: " + (i + 1));

      students.get(i).display();
    }
  }

  // Search student by ID
  public static void searchRecord() {

    System.out.print("Enter Student ID to search: ");
    String searchId = sc.nextLine().trim();

    if (searchId.isEmpty()) {
      System.out.println("Student ID cannot be blank!");
      return;
    }

    ArrayList<Student> students = readRecords();

    for (int i = 0; i < students.size(); i++) {

      if (students.get(i).id.equalsIgnoreCase(searchId)) {

        System.out.println("\nStudent Record Found!");

        students.get(i).display();

        return;
      }
    }

    System.out.println("Student record not found!");
  }

  // Main method
  public static void main(String[] args) {

    int choice = 0;

    // Read file when application starts
    readRecords();

    do {

      System.out.println("\n===== STUDENT RECORD FILE MANAGER =====");
      System.out.println("1. Add Record");
      System.out.println("2. View All Records");
      System.out.println("3. Search by ID");
      System.out.println("4. Exit");

      System.out.print("Enter your choice: ");

      try {

        choice = Integer.parseInt(sc.nextLine());

        switch (choice) {

          case 1:
            addRecord();
            break;

          case 2:
            viewRecords();
            break;

          case 3:
            searchRecord();
            break;

          case 4:
            System.out.println("Program exited successfully!");
            break;

          default:
            System.out.println("Invalid choice! Try again.");
        }

      } catch (NumberFormatException e) {

        System.out.println("Please enter a valid number!");
      }

    } while (choice != 4);

    sc.close();
  }
}
