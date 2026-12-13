class Student {
  static String institute = " The Tech Forge Academy";
  int rollNo;

  Student(int rollNo) {
    this.rollNo = rollNo;
  }

  static void ShowInstitute() {
    System.out.println(institute);
  }
}

public class StaticKeyword {
  public static void main(String[] args) {
    Student.ShowInstitute();
    Student a = new Student(101);
    Student b = new Student(102);
    a.rollNo =30;
    System.out.println(a.rollNo);
    System.out.println(b.rollNo);
    System.out.println(a.institute);

  }
}
