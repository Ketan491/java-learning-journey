import java.util.Scanner;

public class StringToIntegerConversion {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    String str = sc.nextLine();
    try {
      int num = Integer.parseInt(str);
      System.out.println("Converted Integer: " + num);
    } catch (NumberFormatException e) {
      System.out.println("Invalid input. Please enter a valid integer.");
    }

  }
}
