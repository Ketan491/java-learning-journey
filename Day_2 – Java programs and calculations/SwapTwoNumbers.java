public class SwapTwoNumbers {
  public static void main(String[] args) {
    int a = 5;
    int b = 6;

    System.out.println("a is = " + a);
    System.out.println("b is = " + b);
    int empty = a;
    a = b;
    b = empty;

    System.out.println("After Swapping\n a is = " + a);
    System.out.println("b is = " + b);

  }
}
