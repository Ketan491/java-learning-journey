import java.util.Scanner;

public class SimpleMenuUsingSwitch {
  public static void main(String[] args) {
    System.out.println("1. Addition:");
    System.out.println("2. Subtraction:");
    System.out.println("3. Multiplication:");
    System.out.println("4. Division:");
    System.out.print("Enter your choice: ");
    Scanner scanner = new Scanner(System.in);
    int i = scanner.nextInt();
    scanner.close();
    switch (i) {
      case 1:
        System.out.println("You selected Addition");
        break;
      case 2:
        System.out.println("You selected Subtraction");
        break;
      case 3:
        System.out.println("You selected Multiplication");
        break;
      case 4:
        System.out.println("You selected Division");
        break;
      default:
        System.out.println("Invalid choice");
    }
  }
}
