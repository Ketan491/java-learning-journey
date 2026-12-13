public class Finally {
  public static void main(String[] args) {
    try {
      System.out.println("Opening Exception");
      int answer = 10 / 2;
      System.out.println("Answer: " + answer);
    } catch (ArithmeticException e) {
      System.out.println("Calculation failed");
    } finally {
      System.out.println("cleanup step");
    }
  }
}
