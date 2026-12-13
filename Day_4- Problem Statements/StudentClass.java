//Problem 1: Create a Student class with name, rollNumber and branch fields. Create two objects assign values and display each student's details.
class Student {
  String name, branch;
  int roll;

  void assign(String name, String branch, int roll) {
    this.name = name;
    this.branch = branch;
    this.roll = roll;
  }

  void display() {
    System.out.println("Name: " + name + ", Roll: " + roll + ", Branch: " + branch);
  }
}

public class StudentClass {
  public static void main(String[] args) {
    Student obj = new Student();
    Student obj2 = new Student();

    obj.assign("Rahul", "Computer Science", 101);
    obj2.assign("Arya", "Mechanical", 102);

    obj.display();
    obj2.display();
  }
}
