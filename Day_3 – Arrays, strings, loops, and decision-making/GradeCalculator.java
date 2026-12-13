import java.util.Scanner;

public class GradeCalculator {
  public static void main(String[] args) {
    System.out.println("Enter your marks out of 100: ");
    Scanner scanner = new Scanner(System.in);
    int i = scanner.nextInt();
    scanner.close();
    if (i <= 100 && i >= 80) {
      System.out.println("A+");
    } else if (i <= 79 && i >= 70) {
      System.out.println("A");
    } else if (i <= 69 && i >= 60) {
      System.out.println("B");
    } else if (i <= 59 && i >= 50) {
      System.out.println("C");
    } else if (i <= 49 && i >= 40) {
      System.out.println("D");
    } else if (i <= 39 && i >= 0) {
      System.out.println("F");
    } else {
      System.out.println("Invalid marks");

    }

  }
}
