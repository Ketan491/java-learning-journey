public class MultipleCatchBlock {
  public static void main(String[] args) {
    try {
      int[] values = { 10, 20 };
      System.out.println(values[1]);
      int result = 10 / 0;
      System.out.println(result);
    } catch (ArrayIndexOutOfBoundsException e) {
      System.out.println("Invalid Array Position");
    } catch (Exception e) {
      System.out.println("Some Outlet Problem Occurred");
    }
  }
}
