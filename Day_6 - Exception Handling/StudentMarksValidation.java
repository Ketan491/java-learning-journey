
// Student Marks Validation by creating a custom InvalidMarksException. Accept marks from 0 to 100; reject values outside the range and display a clear message.
import java.util.Scanner;

class InvalidMarksException extends Exception {
  public InvalidMarksException(String message) {
    super(message);
  }
}

public class StudentMarksValidation {
  static void validateMarks(int marks) throws InvalidMarksException {
    if (marks < 0 || marks > 100) {
      throw new InvalidMarksException("Invalid marks: " + marks + ". Marks should be between 0 and 100.");
    }
    System.out.println("Valid marks: " + marks);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the Student Marks :");
    int m = sc.nextInt();
    try {
      validateMarks(m);
    } catch (InvalidMarksException e) {
      System.out.println("Exception handled: " + e.getMessage());
    }
  }
}
