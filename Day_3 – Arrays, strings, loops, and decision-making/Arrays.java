public class Arrays {
  public static void main(String[] args) {
    int[] number = { 15, 19, 29, 10, 28 };
    int sum = 0;
    int average = 0;
    int minimum = number[0];
    int maximum = number[0];
    for (int i = 0; i < number.length; i++) {
      sum = sum + number[i];
      average = sum / number.length;
      if (number[i] < minimum) {
        minimum = number[i];
      }
      if (number[i] > maximum) {
        maximum = number[i];
      }
    }
    System.out.println("Sum =" + sum);
    System.out.println("Average is =" + average);
    System.out.println("Minimum is =" + minimum);
    System.out.println("Maximum is =" + maximum);
  }
}
