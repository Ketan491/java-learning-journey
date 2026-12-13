class Rectangle {
  // Data (fields) of the rectangle
  double length;
  double breadth;

  // Constructor: sets length and breadth when the object is created
  Rectangle(double length, double breadth) {
    this.length = length;
    this.breadth = breadth;
  }

  // Method to calculate area
  double calculateArea() {
    return length * breadth;
  }

  // Method to calculate perimeter
  double calculatePerimeter() {
    return 2 * (length + breadth);
  }
}

public class RectangleDemo {
  public static void main(String[] args) {
    Rectangle rect = new Rectangle(12.5, 4.0);

    System.out.println("Length = " + rect.length);
    System.out.println("Breadth = " + rect.breadth);
    System.out.println("Area = " + rect.calculateArea());
    System.out.println("Perimeter = " + rect.calculatePerimeter());
  }
}
