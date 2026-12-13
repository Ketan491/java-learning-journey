//Positive Number Validator

public class PositiveNumberValidator {
  static void checkNumber(int num) {
    if (num <= 0) {
      throw new IllegalArgumentException("Number must be positive.");
    }
    System.out.println("Valid positive number: " + num);
  }

  public static void main(String[] args) {
    try {
      checkNumber(-5);
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
    System.out.println("Program continues.");
  }
}
