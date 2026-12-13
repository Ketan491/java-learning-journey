class Demo {
  public static void main(String[] args) {
    int res = 0;
    Demo2 obj = new Demo2();
    res = obj.num3;
    Demo1 obj2 = new Demo1();
    int res2 = 0;
    res2 = obj2.num1;

  }
}

class Demo1 {
  int num1 = 10;
  protected int num2 = 20;

  void display() {
    System.out.println("Inside Display");
  }

  void fun() {
    System.out.println("Inside Display");
  }

}

class Demo2 {
  int num3 = 30;
  int num4 = 40;

  void display2() {
    System.out.println("Inside Display");
  }

  void fun2() {
    System.out.println("Inside Display");
  }

}
