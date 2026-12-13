public class SuperKeyword {
  public static void main(String[] args) {
    Derived obj = new Derived();
    obj.display();
  }
}

class Base {

  Base() {
    System.out.println("Inside Base Defaulf Constructor");
  }

  Base(int a, int b) {
    System.out.println("Inside Base Parameterised Constructor");
  }

  void display() {
    System.out.println("Inside Display");
  }

}

class Derived extends Base {

  Derived() {
    System.out.println("Inside Derived Defaulf Constructor");
  }

  Derived(int a, int b) {
    super(a, b);
    System.out.println("Inside Base Parameterised Constructor");
  }

  void display1() {
    super.display();
    System.out.println("Inside Derived Display");
  }

}
