public class TwoDimensionalArray {
  public static void main(String[] args) {
    int[][] number = { { 10, 20, 30, 40, 50 }, { 60, 70, 80, 90, 100 } };
    for (int[] row : number) {
      for (int value : row) {
        System.out.print(value + " ");
      }
      System.out.println();
    }
  }
}
