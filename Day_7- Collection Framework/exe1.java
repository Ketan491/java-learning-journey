import java.util.Scanner;

public class exe1 {

  static Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {

    System.out.print("Enter your name: ");
    String name = sc.nextLine();

    int rollNo = getRollNo();
    int marks = getMarks();

    System.out.println("\nName: " + name);
    System.out.println("Roll No: " + rollNo);
    System.out.println("Marks: " + marks);

    sc.close();
  }

  static int getRollNo() {
    try {
      System.out.print("Enter your roll no: ");
      int rollNo = sc.nextInt();

      numvalidator rollValidator = new numvalidator();
      rollValidator.validateRollNo(rollNo);

      return rollNo;

    } catch (InvalidRollExecption e) {
      System.out.println(e.getMessage());
      return getRollNo(); // Recursive call
    }
  }

  static int getMarks() {
    try {
      System.out.print("Enter your marks: ");
      int marks = sc.nextInt();

      marksvalidator marksValidator = new marksvalidator();
      marksValidator.validateMarks(marks);

      return marks;

    } catch (InvalidMarksExecption e) {
      System.out.println(e.getMessage());
      return getMarks(); // Recursive call
    }
  }
}

class InvalidRollExecption extends Exception {
  public InvalidRollExecption(String message) {
    super(message);
  }
}

class InvalidMarksExecption extends Exception {
  public InvalidMarksExecption(String message) {
    super(message);
  }
}

class numvalidator {
  public void validateRollNo(int rollNo) throws InvalidRollExecption {
    if (rollNo <= 0) {
      throw new InvalidRollExecption("Invalid Roll No. Try again!");
    }
    System.out.println("Roll No is valid");
  }
}

class marksvalidator {
  public void validateMarks(int marks) throws InvalidMarksExecption {
    if (marks < 0 || marks > 100) {
      throw new InvalidMarksExecption("Invalid Marks. Try again!");
    }
    System.out.println("Marks are valid");
  }
}
