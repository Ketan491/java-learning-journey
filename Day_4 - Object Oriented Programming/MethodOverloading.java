public class MethodOverloading {
  public static void main(String[] args) {
    OverloadMethod obj = new OverloadMethod();
    obj.addition(10, 20);
    obj.addition(10, 20, 30);
    obj.addition(10, 20, 30, 40);
    obj.addition(10.0f, 20.0f, 30.0f);
  }
}

class OverloadMethod {
  int addition(int a, int b) {
    return a + b;
  }

  int addition(int a, int b, int c) {
    return a + b + c;
  }

  int addition(int a, int b, int c, int d) {
    return a + b + c + d;
  }

  double addition(float a, float b, float c) {
    return a + b + c;
  }
}
