//Employee Details
class Employee {
  int employeeId = 12;
  int salary = 100000;
  String name;

  void assign(String name, int employeeId, int salary) {
    this.name = name;
    this.employeeId = employeeId;
    this.salary = salary;

  }

  void display() {
    System.out.println("name: " + name + ", employeeId: " + employeeId + ", salary: " + salary);
  }

  Employee(int employeeId, int salary) {
    System.out.println("Inside parameterized constructor");
    this.employeeId = employeeId;
    this.salary = salary;
  }
}

public class Employeedetails {
  public static void main(String[] args) {
    Employee obj = new Employee(12, 100000);

    obj.assign("ketan", 12, 100000);

    obj.display();

  }
}
