import java.util.Scanner;

public class Factorial {
  public static void main(String[] args) {
    System.out.println("Enter a number to calculate its factorial:");
    Scanner scanner = new Scanner(System.in);
    int i = scanner.nextInt();
    scanner.close();

    int fact = 1;
    int number = i;
    for (i = 1; i <= number; i++) {
      fact = fact * i;
    }
    System.out.println("Factorial of " + number + " is: " + fact);
  }
}
