import java.io.IOException;

public class CheckedExceptionPropagation {
  static void readData() throws IOException {
    throw new IOException("File reading error occurred.");
  }

  public static void main(String[] args) {
    try {
      readData();
    } catch (IOException e) {
      System.out.println("Exception handled: " + e.getMessage());
    }
    System.out.println("Program continues.");
  }
}
   