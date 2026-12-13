public class ParseUserInput {
  public static void main(String[] args) {
    String input = "12A";
    try {
      int number = Integer.parseInt(input);
      System.out.println("number" + number);
    } catch (NumberFormatException e) {
      System.out.println("Please provide digits only.");
    } finally {
      System.out.println("Input processing finish.");
    }

  }
}
