public class Addition {
  public static void main(String[] args) {
    int sum;
    Arithmatic obj = new Arithmatic(30, 40);
    sum = obj.addition(10, 20);
    System.out.println("Addition of two numbers is: " + sum);
  }

  public static int addition(int a, int b) {
    return a + b;
  }
}

class Arithmatic {
  public Arithmatic() {
    System.out.println("Inside default constructor");
  }

  Arithmatic(int x, int y) {
    System.out.println("Inside parameterized constructor");
  }

  public int addition(int a, int b) {
    return a + b;
  }
}
