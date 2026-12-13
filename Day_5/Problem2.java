public class Problem2 {
  public static void main(String[] args) {

  }
}

class Vehicle {
  int price;
  String name;

  void display() {
    System.out.println("Details:");
  }
}

class brand extends Vehicle {
  int price = 100000;
  String name = "toyota";

  void display1() {
    System.out.println("Details:" + "name:- " + name + "price:-" + price);
  }
}

class speed extends Vehicle {
  int price = 100000;
  String name = "toyota";

  void display() {
    System.out.println("Details:" + "name:- " + name + "price:-" + price);
  }
}
