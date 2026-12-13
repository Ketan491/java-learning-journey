class person {
  String name = "Dog";
  int age = 20;

  person() {
    System.out.println("inside person Default Constructor");
  }

  void display() {
    System.out.println("Inside person Display");
  }

}

class student extends person {
  int rollnumber = 10;
  String branch = "computer";

  student() {
    System.out.println("inside student Default Constructor");
  }

  void display() {
    super.display();
    System.out.println("Inside student Display");
  }
}

public class Problem1 {
  public static void main(String[] args) {
    person obj = new student();
    obj.display();

  }
}
