import java.util.Scanner;

public class BasicCalculator {
  public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
      System.out.println("Enter first number:");
      int a = sc.nextInt();
      System.out.println("Enter second number:");
      int b = sc.nextInt();

      int sum = a + b;
      int difference = a - b;
      int product = a * b;
      int quotient = a / b;
      int remainder = a % b;

      System.out.println("Sum is :-" + sum);
      System.out.println("Difference is :-" + difference);
      System.out.println("Product is :-" + product);
      System.out.println("Quotient is :-" + quotient);
      System.out.println("Remainder is :-" + remainder);
    } catch (Exception e) {
      System.out.println("An error occurred: " + e.getMessage());
    }

  }

}
