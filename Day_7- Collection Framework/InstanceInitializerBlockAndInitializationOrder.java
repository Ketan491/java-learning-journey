class Demo {
  static {
    System.out.println("1. Static Block");
  }
  {
    System.out.println("2. Instance Block");
  }

  Demo() {
    System.out.println("3. Constructor");
  }

}

public class InstanceInitializerBlockAndInitializationOrder {

  public static void main(String[] args) {
    System.out.println("Main static");
    new Demo();
  }
}
